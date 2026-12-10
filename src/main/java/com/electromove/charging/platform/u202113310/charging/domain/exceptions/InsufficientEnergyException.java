package com.electromove.charging.platform.u202113310.charging.domain.exceptions;

/**
 * Thrown when the requested energy exceeds the available energy (HTTP 422).
 *
 * @author Tello Palacios, Fabrizio Rafael
 */
public class InsufficientEnergyException extends ChargingDomainException {

    /**
     * Creates the exception.
     */
    public InsufficientEnergyException() {
        super("error.energy.insufficient");
    }
}
