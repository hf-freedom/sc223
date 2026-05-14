package com.express.controller;

import com.express.entity.ExceptionPackage;
import com.express.service.ExceptionPackageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/exception")
public class ExceptionPackageController {

    @Autowired
    private ExceptionPackageService exceptionPackageService;

    @PostMapping("/register")
    public Map<String, Object> registerException(@RequestBody Map<String, String> params) {
        try {
            ExceptionPackage exceptionPkg = exceptionPackageService.registerException(
                    params.get("packageId"),
                    params.get("reason"),
                    params.get("description")
            );
            return Map.of("success", true, "data", exceptionPkg);
        } catch (Exception e) {
            return Map.of("success", false, "message", e.getMessage());
        }
    }

    @PostMapping("/handle/{id}")
    public Map<String, Object> handleException(@PathVariable String id) {
        try {
            ExceptionPackage exceptionPkg = exceptionPackageService.handleException(id);
            return Map.of("success", true, "data", exceptionPkg);
        } catch (Exception e) {
            return Map.of("success", false, "message", e.getMessage());
        }
    }

    @GetMapping("/list")
    public Map<String, Object> getAllExceptionPackages() {
        try {
            List<ExceptionPackage> exceptionPackages = exceptionPackageService.getAllExceptionPackages();
            return Map.of("success", true, "data", exceptionPackages);
        } catch (Exception e) {
            return Map.of("success", false, "message", e.getMessage());
        }
    }
}
