package com.electromove.charging.platform.u202113310.charging.domain.exceptions;

import lombok.Getter;

/**
 * Base class of the business rule violations of the charging context.
 *
 * @author Tello Palacios, Fabrizio Rafael
 */
@Getter
public abstract class ChargingDomainException extends RuntimeException {

    private final String messageKey;

    /**
     * Creates the exception.
     *
     * @param messageKey the i18n key of the error message
     */
    protected ChargingDomainException(String messageKey) {
        super(messageKey);
        this.messageKey = messageKey;
    }
}
