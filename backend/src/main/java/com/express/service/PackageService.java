package com.express.service;

import com.express.entity.Package;
import com.express.storage.DataStorage;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.UUID;

@Service
public class PackageService {

    public Package inPackage(String packageNo, String phone, String courier, Integer storageDays) {
        Package pkg = new Package();
        pkg.setId(UUID.randomUUID().toString());
        pkg.setPackageNo(packageNo);
        pkg.setPhone(phone);
        pkg.setCourier(courier);
        pkg.setStorageDays(storageDays != null ? storageDays : 3);
        pkg.setStatus("待取件");
        pkg.setInTime(LocalDateTime.now());
        pkg.setIsOverdue(false);

        String shelfLocation = allocateShelf();
        pkg.setShelfLocation(shelfLocation);

        String pickCode = generatePickCode();
        while (DataStorage.PICK_CODE_MAP.containsKey(pickCode)) {
            pickCode = generatePickCode();
        }
        pkg.setPickCode(pickCode);
        DataStorage.PICK_CODE_MAP.put(pickCode, pkg.getId());

        DataStorage.PACKAGE_MAP.put(pkg.getId(), pkg);
        return pkg;
    }

    private String allocateShelf() {
        for (Map.Entry<String, Boolean> entry : DataStorage.SHELF_OCCUPANCY_MAP.entrySet()) {
            if (!entry.getValue()) {
                entry.setValue(true);
                return entry.getKey();
            }
        }
        return "临时区";
    }

    private String generatePickCode() {
        Random random = new Random();
        return String.format("%06d", random.nextInt(1000000));
    }

    public Package pickUp(String pickCode, String phone) {
        String packageId = DataStorage.PICK_CODE_MAP.get(pickCode);
        if (packageId == null) {
            throw new RuntimeException("取件码无效");
        }
        Package pkg = DataStorage.PACKAGE_MAP.get(packageId);
        if (pkg == null) {
            throw new RuntimeException("包裹不存在");
        }
        if (!pkg.getPhone().equals(phone)) {
            throw new RuntimeException("手机号不匹配");
        }
        if (!"待取件".equals(pkg.getStatus())) {
            throw new RuntimeException("包裹状态不正确");
        }
        pkg.setStatus("已取出");
        pkg.setOutTime(LocalDateTime.now());
        DataStorage.SHELF_OCCUPANCY_MAP.put(pkg.getShelfLocation(), false);
        DataStorage.PICK_CODE_MAP.remove(pickCode);
        return pkg;
    }

    public List<Package> batchOut(List<String> packageIds) {
        List<Package> result = new ArrayList<>();
        List<String> errors = new ArrayList<>();
        
        // 第一步：先全部校验，收集所有错误
        for (String packageId : packageIds) {
            Package pkg = DataStorage.PACKAGE_MAP.get(packageId);
            if (pkg == null) {
                errors.add("包裹ID无效: " + packageId);
            } else if (!"待取件".equals(pkg.getStatus())) {
                errors.add("包裹[" + pkg.getPackageNo() + "]状态不正确: " + pkg.getStatus());
            }
        }
        
        // 如果有错误，抛出异常
        if (!errors.isEmpty()) {
            throw new RuntimeException(String.join("; ", errors));
        }
        
        // 第二步：全部校验通过后，统一处理出库
        for (String packageId : packageIds) {
            Package pkg = DataStorage.PACKAGE_MAP.get(packageId);
            pkg.setStatus("已取出");
            pkg.setOutTime(LocalDateTime.now());
            DataStorage.SHELF_OCCUPANCY_MAP.put(pkg.getShelfLocation(), false);
            DataStorage.PICK_CODE_MAP.remove(pkg.getPickCode());
            result.add(pkg);
        }
        return result;
    }

    public List<Package> getAllPackages() {
        return new ArrayList<>(DataStorage.PACKAGE_MAP.values());
    }

    public Package getPackageById(String id) {
        return DataStorage.PACKAGE_MAP.get(id);
    }

    public void checkOverdue() {
        LocalDateTime now = LocalDateTime.now();
        for (Package pkg : DataStorage.PACKAGE_MAP.values()) {
            if ("待取件".equals(pkg.getStatus()) && !pkg.getIsOverdue()) {
                long hours = ChronoUnit.HOURS.between(pkg.getInTime(), now);
                if (hours > pkg.getStorageDays() * 24) {
                    pkg.setIsOverdue(true);
                    if (hours > pkg.getStorageDays() * 24 * 3) {
                        pkg.setOverdueLevel("严重超期");
                    } else {
                        pkg.setOverdueLevel("已超期");
                    }
                    if (!DataStorage.OVERDUE_REMIND_LIST.contains(pkg.getId())) {
                        DataStorage.OVERDUE_REMIND_LIST.add(pkg.getId());
                    }
                }
            }
        }
    }

    public Map<String, Object> getStatistics() {
        int totalPackages = DataStorage.PACKAGE_MAP.size();
        int pendingPackages = 0;
        int pickedPackages = 0;
        int overduePackages = 0;
        int occupiedShelves = 0;

        LocalDateTime today = LocalDateTime.now().toLocalDate().atStartOfDay();
        int todayIn = 0;
        int todayOut = 0;

        for (Package pkg : DataStorage.PACKAGE_MAP.values()) {
            if ("待取件".equals(pkg.getStatus())) {
                pendingPackages++;
            } else if ("已取出".equals(pkg.getStatus())) {
                pickedPackages++;
            }
            if (pkg.getIsOverdue()) {
                overduePackages++;
            }
            if (pkg.getInTime() != null && pkg.getInTime().isAfter(today)) {
                todayIn++;
            }
            if (pkg.getOutTime() != null && pkg.getOutTime().isAfter(today)) {
                todayOut++;
            }
        }

        for (Boolean occupied : DataStorage.SHELF_OCCUPANCY_MAP.values()) {
            if (occupied) {
                occupiedShelves++;
            }
        }

        double shelfRate = (double) occupiedShelves / DataStorage.SHELF_OCCUPANCY_MAP.size() * 100;

        Map<String, Object> stats = new java.util.HashMap<>();
        stats.put("totalPackages", totalPackages);
        stats.put("pendingPackages", pendingPackages);
        stats.put("pickedPackages", pickedPackages);
        stats.put("overduePackages", overduePackages);
        stats.put("occupiedShelves", occupiedShelves);
        stats.put("totalShelves", DataStorage.SHELF_OCCUPANCY_MAP.size());
        stats.put("shelfOccupancyRate", String.format("%.2f", shelfRate) + "%");
        stats.put("todayIn", todayIn);
        stats.put("todayOut", todayOut);
        return stats;
    }
}
