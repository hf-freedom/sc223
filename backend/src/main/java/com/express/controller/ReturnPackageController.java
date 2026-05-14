package com.express.controller;

import com.express.entity.ReturnPackage;
import com.express.service.ReturnPackageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/return")
public class ReturnPackageController {

    @Autowired
    private ReturnPackageService returnPackageService;

    @PostMapping("/create")
    public Map<String, Object> createReturn(@RequestBody Map<String, String> params) {
        try {
            ReturnPackage returnPkg = returnPackageService.createReturn(
                    params.get("packageId"),
                    params.get("reason"),
                    params.get("returnAddress")
            );
            return Map.of("success", true, "data", returnPkg);
        } catch (Exception e) {
            return Map.of("success", false, "message", e.getMessage());
        }
    }

    @PostMapping("/send/{id}")
    public Map<String, Object> sendReturn(@PathVariable String id) {
        try {
            ReturnPackage returnPkg = returnPackageService.sendReturn(id);
            return Map.of("success", true, "data", returnPkg);
        } catch (Exception e) {
            return Map.of("success", false, "message", e.getMessage());
        }
    }

    @GetMapping("/list")
    public Map<String, Object> getAllReturnPackages() {
        try {
            List<ReturnPackage> returnPackages = returnPackageService.getAllReturnPackages();
            return Map.of("success", true, "data", returnPackages);
        } catch (Exception e) {
            return Map.of("success", false, "message", e.getMessage());
        }
    }
}
