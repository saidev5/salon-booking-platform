package com.saidev.salon.exception;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.exc.InvalidFormatException;
import com.fasterxml.jackson.databind.exc.MismatchedInputException;
import com.fasterxml.jackson.core.JsonParseException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;

@RestControllerAdvice
public class GlobalExceptionHandler {

    // fieldErrors is only present for validation failures; NON_NULL keeps it out of other error bodies.
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public record ErrorResponse(int status, String error, String message, LocalDateTime timestamp,
                                Map<String, String> fieldErrors) {
    }

    @ExceptionHandler(SalonNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleSalonNotFound(SalonNotFoundException ex) {
        return build(HttpStatus.NOT_FOUND, ex.getMessage(), null);
    }

    // Business-rule violations from the service (e.g. openTime not before closeTime).
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ErrorResponse> handleIllegalArgument(IllegalArgumentException ex) {
        return build(HttpStatus.BAD_REQUEST, ex.getMessage(), null);
    }

    // @Valid on a @RequestBody failed: one entry per invalid field.
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidation(MethodArgumentNotValidException ex) {
        Map<String, String> fieldErrors = ex.getBindingResult().getFieldErrors().stream()
                .collect(Collectors.toMap(
                        fe -> fe.getField(),
                        fe -> fe.getDefaultMessage() == null ? "Invalid value" : fe.getDefaultMessage(),
                        (first, second) -> first + "; " + second,   // a field can fail more than one rule
                        LinkedHashMap::new));
        return build(HttpStatus.BAD_REQUEST, "Validation failed", fieldErrors);
    }

    // The body could not be turned into a SalonRequest: broken JSON or a value of the wrong type/format.
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ErrorResponse> handleUnreadable(HttpMessageNotReadableException ex) {
        return build(HttpStatus.BAD_REQUEST, describeUnreadable(ex.getCause()), null);
    }

    private String describeUnreadable(Throwable cause) {
        if (cause instanceof InvalidFormatException ife) {
            return "Invalid value '" + ife.getValue() + "' for field '" + fieldPath(ife)
                    + "': expected " + expectedFormat(ife.getTargetType());
        }
        if (cause instanceof MismatchedInputException mie && !mie.getPath().isEmpty()) {
            return "Invalid value for field '" + fieldPath(mie) + "': expected "
                    + expectedFormat(mie.getTargetType());
        }
        if (cause instanceof JsonParseException) {
            return "Malformed JSON request body";
        }
        return "Request body is missing or unreadable";
    }

    private String fieldPath(JsonMappingException ex) {
        return ex.getPath().stream()
                .map(ref -> ref.getFieldName() != null ? ref.getFieldName() : "[" + ref.getIndex() + "]")
                .collect(Collectors.joining("."));
    }

    private String expectedFormat(Class<?> type) {
        if (type == null) {
            return "a different type";
        }
        if (type == LocalTime.class) {
            return "a time in HH:mm format, e.g. 09:30";
        }
        if (type == LocalDate.class) {
            return "a date in yyyy-MM-dd format";
        }
        if (Number.class.isAssignableFrom(type)) {
            return "a number";
        }
        return "a value of type " + type.getSimpleName();
    }

    private ResponseEntity<ErrorResponse> build(HttpStatus status, String message, Map<String, String> fieldErrors) {
        ErrorResponse body = new ErrorResponse(status.value(), status.getReasonPhrase(), message,
                LocalDateTime.now(), fieldErrors);
        return ResponseEntity.status(status).body(body);
    }
}
