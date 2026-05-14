package com.express.controller;

import com.express.entity.Package;
import com.express.service.PackageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/package")
public class PackageController {

    @Autowired
    private PackageService packageService;

    @PostMapping("/in")
    public Map<String, Object> inPackage(@RequestBody Map<String, String> params) {
        try {
            Package pkg = packageService.inPackage(
                    params.get("packageNo"),
                    params.get("phone"),
                    params.get("courier"),
                    params.get("storageDays") != null ? Integer.parseInt(params.get("storageDays")) : null
            );
            return Map.of("success", true, "data", pkg);
        } catch (Exception e) {
            return Map.of("success", false, "message", e.getMessage());
        }
    }

    @PostMapping("/pickup")
    public Map<String, Object> pickUp(@RequestBody Map<String, String> params) {
        try {
            Package pkg = packageService.pickUp(params.get("pickCode"), params.get("phone"));
            return Map.of("success", true, "data", pkg);
        } catch (Exception e) {
            return Map.of("success", false, "message", e.getMessage());
        }
    }

    @PostMapping("/batchOut")
    public Map<String, Object> batchOut(@RequestBody Map<String, List<String>> params) {
        try {
            List<Package> packages = packageService.batchOut(params.get("packageIds"));
            return Map.of("success", true, "data", packages);
        } catch (Exception e) {
            return Map.of("success", false, "message", e.getMessage());
        }
    }

    @GetMapping("/list")
    public Map<String, Object> getAllPackages() {
        try {
            List<Package> packages = packageService.getAllPackages();
            return Map.of("success", true, "data", packages);
        } catch (Exception e) {
            return Map.of("success", false, "message", e.getMessage());
        }
    }

    @GetMapping("/statistics")
    public Map<String, Object> getStatistics() {
        try {
            Map<String, Object> stats = packageService.getStatistics();
            return Map.of("success", true, "data", stats);
        } catch (Exception e) {
            return Map.of("success", false, "message", e.getMessage());
        }
    }
}
