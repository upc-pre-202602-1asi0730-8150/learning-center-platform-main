package com.electromove.charging.platform.u202113310.shared.interfaces.rest.transform;

import com.electromove.charging.platform.u202113310.shared.application.result.ApplicationError;
import com.electromove.charging.platform.u202113310.shared.application.result.ApplicationErrorType;
import com.electromove.charging.platform.u202113310.shared.interfaces.rest.resources.ErrorResource;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

/**
 * Assembles localized error responses from application errors.
 *
 * @author Tello Palacios, Fabrizio Rafael
 */
@Component
public class ErrorResourceAssembler {

    private final MessageSource messageSource;

    /**
     * Creates the assembler.
     *
     * @param messageSource the message source holding the i18n bundles
     */
    public ErrorResourceAssembler(MessageSource messageSource) {
        this.messageSource = messageSource;
    }

    /**
     * Maps an error category to its HTTP status.
     *
     * @param type the category
     * @return the HTTP status
     */
    public static HttpStatus toStatus(ApplicationErrorType type) {
        return switch (type) {
            case VALIDATION -> HttpStatus.BAD_REQUEST;
            case NOT_FOUND -> HttpStatus.NOT_FOUND;
            case CONFLICT -> HttpStatus.CONFLICT;
            case BUSINESS_RULE_VIOLATION -> HttpStatus.valueOf(422);
            case UNEXPECTED -> HttpStatus.INTERNAL_SERVER_ERROR;
        };
    }

    /**
     * Builds the response for an application error.
     *
     * @param error the error
     * @return the response with the error body
     */
    public ResponseEntity<ErrorResource> toResponse(ApplicationError error) {
        return toResponse(toStatus(error.type()), localize(error.messageKey()));
    }

    /**
     * Builds the response for a status and an already localized message.
     *
     * @param status  the HTTP status
     * @param message the localized message
     * @return the response with the error body
     */
    public ResponseEntity<ErrorResource> toResponse(HttpStatus status, String message) {
        return ResponseEntity.status(status).body(new ErrorResource(status.value(), message));
    }

    /**
     * Resolves a message key using the locale of the current request.
     *
     * @param messageKey the key
     * @return the localized message, or the key itself when it is missing
     */
    public String localize(String messageKey) {
        return messageSource.getMessage(messageKey, null, messageKey, LocaleContextHolder.getLocale());
    }
}
