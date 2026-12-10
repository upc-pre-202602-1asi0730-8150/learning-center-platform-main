package com.electromove.charging.platform.u202113310.shared.domain.model.valueobjects;

import com.electromove.charging.platform.u202113310.shared.domain.exceptions.DomainValidationException;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

/**
 * Immutable value object that represents an amount of energy.
 *
 * <p>The amount is mandatory, non-negative, has at most two decimals and fits in a
 * {@code DECIMAL(15,2)} column without any rounding. Equality ignores the decimal scale
 * ({@code 10.0 KWH} equals {@code 10.00 KWH}) but never converts units.</p>
 *
 * @param amount the non-negative amount
 * @param unit   the unit of the amount
 * @author Tello Palacios, Fabrizio Rafael
 */
public record Energy(BigDecimal amount, EnergyUnit unit) {

    private static final int MAX_SCALE = 2;
    private static final int MAX_INTEGER_DIGITS = 13;

    /**
     * Validates and normalizes the energy to scale two.
     */
    public Energy {
        if (amount == null || unit == null) {
            throw new DomainValidationException("error.energy.required");
        }
        if (amount.signum() < 0) {
            throw new DomainValidationException("error.energy.negative");
        }
        var stripped = amount.signum() == 0 ? BigDecimal.ZERO : amount.stripTrailingZeros();
        if (stripped.scale() > MAX_SCALE) {
            throw new DomainValidationException("error.energy.scale");
        }
        var integerDigits = stripped.precision() - stripped.scale();
        if (integerDigits > MAX_INTEGER_DIGITS) {
            throw new DomainValidationException("error.energy.precision");
        }
        amount = stripped.setScale(MAX_SCALE, RoundingMode.UNNECESSARY);
    }

    /**
     * Subtracts another energy of the same unit and returns a new instance.
     *
     * @param other the energy to subtract
     * @return a new {@link Energy} with the difference
     * @throws DomainValidationException if the units differ or the result would be negative
     */
    public Energy subtract(Energy other) {
        Objects.requireNonNull(other);
        if (this.unit != other.unit) {
            throw new DomainValidationException("error.energy.unit-mismatch");
        }
        var result = this.amount.subtract(other.amount);
        if (result.signum() < 0) {
            throw new DomainValidationException("error.energy.negative");
        }
        return new Energy(result, this.unit);
    }

    /**
     * Tells whether the amount is strictly greater than zero.
     *
     * @return true when the amount is positive
     */
    public boolean isPositive() {
        return amount.signum() > 0;
    }

    /**
     * Tells whether both energies use the same unit.
     *
     * @param other the other energy
     * @return true when the units are equal
     */
    public boolean hasSameUnitAs(Energy other) {
        return this.unit == other.unit;
    }

    /**
     * Tells whether this amount is greater than the amount of the other energy (same unit expected).
     *
     * @param other the other energy
     * @return true when this amount is greater
     */
    public boolean isGreaterThan(Energy other) {
        return this.amount.compareTo(other.amount) > 0;
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof Energy other
                && this.unit == other.unit
                && this.amount.compareTo(other.amount) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(amount.stripTrailingZeros(), unit);
    }
}
