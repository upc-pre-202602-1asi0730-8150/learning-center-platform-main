package com.electromove.charging.platform.u202113310;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

/**
 * Entry point of the ElectroMove Charging Platform.
 *
 * @author Tello Palacios, Fabrizio Rafael
 */
@SpringBootApplication
@EnableJpaAuditing
public class ChargingPlatformApplication {

    /**
     * Starts the application.
     *
     * @param args command line arguments
     */
    public static void main(String[] args) {
        SpringApplication.run(ChargingPlatformApplication.class, args);
    }
}
