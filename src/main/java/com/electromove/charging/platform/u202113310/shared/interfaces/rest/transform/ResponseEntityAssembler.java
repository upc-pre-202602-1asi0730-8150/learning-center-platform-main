package com.electromove.charging.platform.u202113310.shared.interfaces.rest.transform;

import com.electromove.charging.platform.u202113310.shared.application.result.ApplicationError;
import com.electromove.charging.platform.u202113310.shared.application.result.Result;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

import java.util.function.Function;

/**
 * Translates application {@link Result} values into HTTP responses.
 *
 * @author Tello Palacios, Fabrizio Rafael
 */
@Component
public class ResponseEntityAssembler {

    private final ErrorResourceAssembler errorResourceAssembler;

    /**
     * Creates the assembler.
     *
     * @param errorResourceAssembler the assembler used for failures
     */
    public ResponseEntityAssembler(ErrorResourceAssembler errorResourceAssembler) {
        this.errorResourceAssembler = errorResourceAssembler;
    }

    /**
     * Converts a result into an HTTP response.
     *
     * @param result                   the application result
     * @param successResourceAssembler maps the success value to the response resource
     * @param successStatus            the status used for success
     * @param <T>                      success value type
     * @param <R>                      response resource type
     * @return the response entity
     */
    public <T, R> ResponseEntity<?> toResponseEntityFromResult(
            Result<T, ApplicationError> result,
            Function<T, R> successResourceAssembler,
            HttpStatusCode successStatus) {
        return switch (result) {
            case Result.Success<T, ApplicationError> success ->
                    new ResponseEntity<>(successResourceAssembler.apply(success.value()), successStatus);
            case Result.Failure<T, ApplicationError> failure ->
                    errorResourceAssembler.toResponse(failure.error());
        };
    }
}
