package com.electromove.charging.platform.u202113310.shared.infrastructure.time.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.Clock;
import java.time.ZoneId;

/**
 * Provides the application {@link Clock}, fixed to the America/Lima time zone.
 *
 * @author Tello Palacios, Fabrizio Rafael
 */
@Configuration
public class ClockConfiguration {

    /** Time zone used to validate request timestamps. */
    public static final ZoneId LIMA = ZoneId.of("America/Lima");

    /**
     * Creates the clock used by the application.
     *
     * @return a system clock in the America/Lima zone
     */
    @Bean
    public Clock applicationClock() {
        return Clock.system(LIMA);
    }
}
