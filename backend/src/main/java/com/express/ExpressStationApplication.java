package com.express;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class ExpressStationApplication {
    public static void main(String[] args) {
        SpringApplication.run(ExpressStationApplication.class, args);
    }
}
