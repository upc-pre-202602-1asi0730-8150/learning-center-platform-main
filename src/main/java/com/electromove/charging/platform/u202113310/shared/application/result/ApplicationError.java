package com.electromove.charging.platform.u202113310.shared.application.result;

import org.jspecify.annotations.NullMarked;

/**
 * Represents an error that occurred in the application layer.
 * It carries a category and an i18n message key, so the interfaces layer can localize it.
 *
 * @param type       the error category
 * @param messageKey the key of the localized message in the {@code messages} bundles
 * @author Tello Palacios, Fabrizio Rafael
 */
@NullMarked
public record ApplicationError(ApplicationErrorType type, String messageKey) {

    /**
     * Creates a validation error (HTTP 400).
     *
     * @param messageKey the message key
     * @return the error
     */
    public static ApplicationError validation(String messageKey) {
        return new ApplicationError(ApplicationErrorType.VALIDATION, messageKey);
    }

    /**
     * Creates a not found error (HTTP 404).
     *
     * @param messageKey the message key
     * @return the error
     */
    public static ApplicationError notFound(String messageKey) {
        return new ApplicationError(ApplicationErrorType.NOT_FOUND, messageKey);
    }

    /**
     * Creates a conflict error (HTTP 409).
     *
     * @param messageKey the message key
     * @return the error
     */
    public static ApplicationError conflict(String messageKey) {
        return new ApplicationError(ApplicationErrorType.CONFLICT, messageKey);
    }

    /**
     * Creates a business rule violation error (HTTP 422).
     *
     * @param messageKey the message key
     * @return the error
     */
    public static ApplicationError businessRuleViolation(String messageKey) {
        return new ApplicationError(ApplicationErrorType.BUSINESS_RULE_VIOLATION, messageKey);
    }

    /**
     * Creates an unexpected error (HTTP 500).
     *
     * @param messageKey the message key
     * @return the error
     */
    public static ApplicationError unexpected(String messageKey) {
        return new ApplicationError(ApplicationErrorType.UNEXPECTED, messageKey);
    }
}
