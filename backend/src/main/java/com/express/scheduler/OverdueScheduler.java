package com.express.scheduler;

import com.express.service.PackageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class OverdueScheduler {

    @Autowired
    private PackageService packageService;

    @Scheduled(fixedRate = 60000)
    public void checkOverduePackages() {
        packageService.checkOverdue();
    }
}
