package com.example.carsapi.services;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class CarCleanupJob
{

    private static final Logger log = LoggerFactory.getLogger(CarCleanupJob.class);

    private final CarService carService;
    private final int minPower;

    public CarCleanupJob(CarService carService,
                         @Value("${cars.cleanup.min-power:100}") int minPower) {
        this.carService = carService;
        this.minPower = minPower;
    }

    @Scheduled(fixedRateString = "${cars.cleanup.rate-ms:60000}")
    public void cleanup() {
        int deleted = carService.deleteWeakCars(minPower);
        if (deleted > 0) {
            log.info("Cleanup: deleted cars with power below {} hp: {}", minPower, deleted);
        }
    }
}

