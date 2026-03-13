package com.andreiromila.pricing.infrastructure.rest.exception;

import com.andreiromila.pricing.domain.exception.PriceNotFoundException;
import com.andreiromila.pricing.infrastructure.rest.dto.ErrorDetails;
import com.andreiromila.pricing.infrastructure.rest.dto.ValidationError;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.List;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(PriceNotFoundException.class)
    public ResponseEntity<ErrorDetails> handlePriceNotFound(PriceNotFoundException e, HttpServletRequest request) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(new ErrorDetails("NOT_FOUND", e.getMessage(), request.getServletPath(), LocalDateTime.now()));
    }

    @ExceptionHandler(BindException.class)
    public ResponseEntity<ErrorDetails> handleBindException(BindException e, HttpServletRequest request) {

        List<ValidationError> validationErrors = e.getBindingResult().getFieldErrors().stream()
                .map(error -> new ValidationError(error.getField(), error.getDefaultMessage()))
                .toList();

        ErrorDetails errorBody = new ErrorDetails(
                "INVALID_PARAMETER",
                "One or more request parameters are invalid or missing.",
                validationErrors,
                request.getServletPath(),
                LocalDateTime.now()
        );

        return ResponseEntity.badRequest()
                .body(errorBody);
    }

    /**
     * Final fallback for any unhandled exception.
     * Returns 500 Internal Server Error and logs the stack trace.
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorDetails> handleGeneralException(Exception e, HttpServletRequest request) {

        // Log this unexpected exception
        log.error("Unhandled exception occurred at path: {}", request.getServletPath(), e);

        ErrorDetails errorBody = new ErrorDetails(
                "INTERNAL_SERVER_ERROR",
                "An unexpected error occurred. Please contact technical support.",
                request.getServletPath(),
                LocalDateTime.now()
        );

        return ResponseEntity.internalServerError()
                .body(errorBody);
    }
}
