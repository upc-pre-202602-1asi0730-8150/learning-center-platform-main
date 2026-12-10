package com.electromove.charging.platform.u202113310.charging.domain.exceptions;

/**
 * Thrown when the charging station is not eligible for charging (HTTP 409).
 *
 * @author Tello Palacios, Fabrizio Rafael
 */
public class StationUnavailableException extends ChargingDomainException {

    /**
     * Creates the exception.
     */
    public StationUnavailableException() {
        super("error.station.unavailable");
    }
}
