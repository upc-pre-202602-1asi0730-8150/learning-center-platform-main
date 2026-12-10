package com.electromove.charging.platform.u202113310.shared.interfaces.rest;

import com.electromove.charging.platform.u202113310.shared.application.result.ApplicationError;
import com.electromove.charging.platform.u202113310.shared.domain.exceptions.DomainValidationException;
import com.electromove.charging.platform.u202113310.shared.interfaces.rest.resources.ErrorResource;
import com.electromove.charging.platform.u202113310.shared.interfaces.rest.transform.ErrorResourceAssembler;
import org.springframework.dao.OptimisticLockingFailureException;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.ErrorResponse;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import java.util.stream.Collectors;

/**
 * Global exception handler. Every error is answered with the body
 * {@code {"status": <code>, "message": "<localized message>"}}.
 *
 * @author Tello Palacios, Fabrizio Rafael
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    private final ErrorResourceAssembler errorResourceAssembler;

    /**
     * Creates the handler.
     *
     * @param errorResourceAssembler the assembler of error responses
     */
    public GlobalExceptionHandler(ErrorResourceAssembler errorResourceAssembler) {
        this.errorResourceAssembler = errorResourceAssembler;
    }

    /**
     * Handles failed bean validation of request bodies (HTTP 400).
     *
     * @param ex the validation exception
     * @return the error response
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResource> handleMethodArgumentNotValid(MethodArgumentNotValidException ex) {
        var fields = ex.getBindingResult().getFieldErrors().stream()
                .map(error -> error.getField())
                .distinct()
                .collect(Collectors.joining(", "));
        var message = errorResourceAssembler.localize("error.validation");
        if (!fields.isBlank()) {
            message = message + " (" + fields + ")";
        }
        return errorResourceAssembler.toResponse(HttpStatus.BAD_REQUEST, message);
    }

    /**
     * Handles malformed JSON, unknown enum values and badly formatted dates (HTTP 400).
     *
     * @param ex the exception
     * @return the error response
     */
    @ExceptionHandler({HttpMessageNotReadableException.class, MethodArgumentTypeMismatchException.class})
    public ResponseEntity<ErrorResource> handleUnreadable(Exception ex) {
        return errorResourceAssembler.toResponse(ApplicationError.validation("error.validation.malformed"));
    }

    /**
     * Handles domain invariant violations (HTTP 400).
     *
     * @param ex the exception
     * @return the error response
     */
    @ExceptionHandler(DomainValidationException.class)
    public ResponseEntity<ErrorResource> handleDomainValidation(DomainValidationException ex) {
        return errorResourceAssembler.toResponse(ApplicationError.validation(ex.getMessageKey()));
    }

    /**
     * Handles invalid arguments (HTTP 400).
     *
     * @param ex the exception
     * @return the error response
     */
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ErrorResource> handleIllegalArgument(IllegalArgumentException ex) {
        return errorResourceAssembler.toResponse(ApplicationError.validation("error.validation"));
    }

    /**
     * Handles optimistic locking failures caused by concurrent requests (HTTP 409).
     *
     * @param ex the exception
     * @return the error response
     */
    @ExceptionHandler(OptimisticLockingFailureException.class)
    public ResponseEntity<ErrorResource> handleOptimisticLocking(OptimisticLockingFailureException ex) {
        return errorResourceAssembler.toResponse(ApplicationError.conflict("error.station.unavailable"));
    }

    /**
     * Handles every other exception. Framework exceptions that already know their HTTP status
     * (for example 405 or 404) keep it; anything else becomes HTTP 500.
     *
     * @param ex the exception
     * @return the error response
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResource> handleException(Exception ex) {
        if (ex instanceof ErrorResponse errorResponse) {
            HttpStatusCode status = errorResponse.getStatusCode();
            var key = status.is4xxClientError() ? "error.request.rejected" : "error.unexpected";
            return ResponseEntity.status(status)
                    .body(new ErrorResource(status.value(), errorResourceAssembler.localize(key)));
        }
        return errorResourceAssembler.toResponse(ApplicationError.unexpected("error.unexpected"));
    }
}
