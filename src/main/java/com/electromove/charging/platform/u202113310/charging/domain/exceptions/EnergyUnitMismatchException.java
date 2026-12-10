package com.electromove.charging.platform.u202113310.charging.domain.exceptions;

/**
 * Thrown when the requested energy unit differs from the station unit (HTTP 422).
 *
 * @author Tello Palacios, Fabrizio Rafael
 */
public class EnergyUnitMismatchException extends ChargingDomainException {

    /**
     * Creates the exception.
     */
    public EnergyUnitMismatchException() {
        super("error.energy.unit-mismatch");
    }
}
