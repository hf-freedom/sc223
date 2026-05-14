package com.express.service;

import com.express.entity.ExceptionPackage;
import com.express.entity.Package;
import com.express.storage.DataStorage;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class ExceptionPackageService {

    public ExceptionPackage registerException(String packageId, String reason, String description) {
        Package pkg = DataStorage.PACKAGE_MAP.get(packageId);
        if (pkg == null) {
            throw new RuntimeException("包裹不存在");
        }

        ExceptionPackage exceptionPkg = new ExceptionPackage();
        exceptionPkg.setId(UUID.randomUUID().toString());
        exceptionPkg.setPackageId(packageId);
        exceptionPkg.setPackageNo(pkg.getPackageNo());
        exceptionPkg.setPhone(pkg.getPhone());
        exceptionPkg.setReason(reason);
        exceptionPkg.setDescription(description);
        exceptionPkg.setStatus("待处理");
        exceptionPkg.setCreateTime(LocalDateTime.now());

        DataStorage.EXCEPTION_PACKAGE_MAP.put(exceptionPkg.getId(), exceptionPkg);
        return exceptionPkg;
    }

    public ExceptionPackage handleException(String id) {
        ExceptionPackage exceptionPkg = DataStorage.EXCEPTION_PACKAGE_MAP.get(id);
        if (exceptionPkg == null) {
            throw new RuntimeException("异常件不存在");
        }
        exceptionPkg.setStatus("已处理");
        exceptionPkg.setHandleTime(LocalDateTime.now());
        return exceptionPkg;
    }

    public List<ExceptionPackage> getAllExceptionPackages() {
        return new ArrayList<>(DataStorage.EXCEPTION_PACKAGE_MAP.values());
    }
}
