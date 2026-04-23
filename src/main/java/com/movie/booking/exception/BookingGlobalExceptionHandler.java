package com.movie.booking.exception;

import com.movie.booking.model.response.BookingApiResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.ConstraintViolationException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import java.util.stream.Collectors;

@Slf4j
@RestControllerAdvice
public class BookingGlobalExceptionHandler {

    // ── 404 Not Found ─────────────────────────────────────────────────────────

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<BookingApiResponse<?>> handleNotFound(
            ResourceNotFoundException ex, HttpServletRequest req) {

        log.warn("Resource not found | path={} message={}", req.getRequestURI(), ex.getMessage());

        BookingApiResponse<?> apiResponse = BookingApiResponse.error(
                HttpStatus.NOT_FOUND,
                "RESOURCE_NOT_FOUND",
                ex.getMessage(),
                req.getRequestURI());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(apiResponse);
    }

    // ── 400 Bad Request ───────────────────────────────────────────────────────

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<BookingApiResponse<?>> handleIllegalArgument(
            IllegalArgumentException ex, HttpServletRequest request) {

        log.warn("Illegal argument | path={} message={}", request.getRequestURI(), ex.getMessage());

        BookingApiResponse<?> apiResponse = BookingApiResponse.error(
                HttpStatus.BAD_REQUEST,
                "INVALID_ARGUMENT",
                ex.getMessage(),
                request.getRequestURI());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(apiResponse);
    }

    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<BookingApiResponse<?>> handleConstraintViolation(
            ConstraintViolationException ex, HttpServletRequest request) {

        String message = ex.getConstraintViolations().stream()
                .map(v -> v.getPropertyPath() + ": " + v.getMessage())
                .collect(Collectors.joining("; "));

        log.warn("Constraint violation | path={} violations={}", request.getRequestURI(), message);

        BookingApiResponse<?> apiResponse = BookingApiResponse.error(
                HttpStatus.BAD_REQUEST,
                "VALIDATION_FAILED",
                message,
                request.getRequestURI());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(apiResponse);
    }

    @ExceptionHandler(MissingServletRequestParameterException.class)
    public ResponseEntity<BookingApiResponse<?>> handleMissingParam(
            MissingServletRequestParameterException ex, HttpServletRequest request) {

        String message = "Required parameter '" + ex.getParameterName() + "' is missing";

        log.warn("Missing parameter | path={} param={}", request.getRequestURI(), ex.getParameterName());

        BookingApiResponse<?> apiResponse = BookingApiResponse.error(
                HttpStatus.BAD_REQUEST,
                "MISSING_PARAMETER",
                message,
                request.getRequestURI());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(apiResponse);
    }

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<BookingApiResponse<?>> handleTypeMismatch(
            MethodArgumentTypeMismatchException ex, HttpServletRequest request) {

        String message = "Invalid value '" + ex.getValue()
                + "' for parameter '" + ex.getName() + "'";

        log.warn("Type mismatch | path={} param={} value={}",
                request.getRequestURI(), ex.getName(), ex.getValue());

        BookingApiResponse<?> apiResponse = BookingApiResponse.error(HttpStatus.BAD_REQUEST,
                "TYPE_MISMATCH",
                message,
                request.getRequestURI());

        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(apiResponse);
    }

    // ── 500 Internal Server Error ─────────────────────────────────────────────

    @ExceptionHandler(Exception.class)
    public ResponseEntity<BookingApiResponse<?>> handleGeneral(
            Exception ex, HttpServletRequest request) {

        log.error("Unhandled exception | path={} error={}",
                request.getRequestURI(), ex.getMessage(), ex);

        BookingApiResponse<?> apiResponse =BookingApiResponse.error(
                HttpStatus.INTERNAL_SERVER_ERROR,
                "INTERNAL_SERVER_ERROR",
                "An unexpected error occurred. Please try again later.",
                request.getRequestURI());
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(apiResponse);
    }
}
