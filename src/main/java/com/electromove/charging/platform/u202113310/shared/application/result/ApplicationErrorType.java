package com.electromove.charging.platform.u202113310.shared.application.result;

/**
 * Categories of application errors. Each category maps to one HTTP status in the interfaces layer.
 *
 * @author Tello Palacios, Fabrizio Rafael
 */
public enum ApplicationErrorType {
    /** Input data is invalid (HTTP 400). */
    VALIDATION,
    /** The requested resource does not exist (HTTP 404). */
    NOT_FOUND,
    /** The request conflicts with the current state (HTTP 409). */
    CONFLICT,
    /** A business rule rejected the request (HTTP 422). */
    BUSINESS_RULE_VIOLATION,
    /** Unexpected failure (HTTP 500). */
    UNEXPECTED
}
