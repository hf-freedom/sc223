package com.express.service;

import com.express.entity.Package;
import com.express.entity.ReturnPackage;
import com.express.storage.DataStorage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class ReturnPackageService {

    @Autowired
    private PackageService packageService;

    public ReturnPackage createReturn(String packageId, String reason, String returnAddress) {
        Package pkg = DataStorage.PACKAGE_MAP.get(packageId);
        if (pkg == null) {
            throw new RuntimeException("包裹不存在");
        }
        if (!pkg.getIsOverdue()) {
            throw new RuntimeException("非超期包裹不能退回");
        }

        ReturnPackage returnPkg = new ReturnPackage();
        returnPkg.setId(UUID.randomUUID().toString());
        returnPkg.setPackageId(packageId);
        returnPkg.setPackageNo(pkg.getPackageNo());
        returnPkg.setPhone(pkg.getPhone());
        returnPkg.setReason(reason);
        returnPkg.setReturnAddress(returnAddress);
        returnPkg.setStatus("待寄出");
        returnPkg.setCreateTime(LocalDateTime.now());

        DataStorage.RETURN_PACKAGE_MAP.put(returnPkg.getId(), returnPkg);

        pkg.setStatus("退回中");
        DataStorage.SHELF_OCCUPANCY_MAP.put(pkg.getShelfLocation(), false);
        DataStorage.PICK_CODE_MAP.remove(pkg.getPickCode());

        return returnPkg;
    }

    public ReturnPackage sendReturn(String id) {
        ReturnPackage returnPkg = DataStorage.RETURN_PACKAGE_MAP.get(id);
        if (returnPkg == null) {
            throw new RuntimeException("退回件不存在");
        }
        returnPkg.setStatus("已寄出");
        returnPkg.setSendTime(LocalDateTime.now());

        Package pkg = DataStorage.PACKAGE_MAP.get(returnPkg.getPackageId());
        if (pkg != null) {
            pkg.setStatus("已退回");
        }

        return returnPkg;
    }

    public List<ReturnPackage> getAllReturnPackages() {
        return new ArrayList<>(DataStorage.RETURN_PACKAGE_MAP.values());
    }
}
