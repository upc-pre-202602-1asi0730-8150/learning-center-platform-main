package com.electromove.charging.platform.u202113310.shared.domain.exceptions;

import lombok.Getter;

/**
 * Thrown when data violates a domain invariant (malformed or out-of-range values).
 * It is translated to HTTP 400 by the global exception handler.
 *
 * @author Tello Palacios, Fabrizio Rafael
 */
@Getter
public class DomainValidationException extends RuntimeException {

    private final String messageKey;

    /**
     * Creates the exception.
     *
     * @param messageKey the i18n key of the error message
     */
    public DomainValidationException(String messageKey) {
        super(messageKey);
        this.messageKey = messageKey;
    }
}
