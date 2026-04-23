package com.movie.booking.model.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.time.Instant;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class BookingApiResponse<T> {

    // ─────────────────────────────────────────────────────────────────────────
    // Envelope fields
    // ─────────────────────────────────────────────────────────────────────────

    /**
     * {@code true} for every 2xx response.
     * {@code false} for every 4xx / 5xx response.
     * Always present — clients should check this first before reading {@code data}.
     */
    private boolean success;

    /**
     * Short human-readable summary of the outcome.
     * e.g. "3 theatre(s) found with shows.", "Booking confirmed."
     * Present on success responses; omitted on errors
     * (clients should read {@link ErrorDetail#getMessage()} instead).
     */
    private String message;

    /**
     * The response payload.
     * <ul>
     *   <li>On success: a DTO, a {@link PagedData}, or a {@link List}.</li>
     *   <li>On error: always {@code null} — read {@link #error} instead.</li>
     * </ul>
     * Omitted from JSON when null ({@code @JsonInclude(NON_NULL)}).
     */
    private T data;

    /**
     * Structured error detail.
     * Present only on non-2xx responses; null on success.
     *
     * @see ErrorDetail
     */
    private ErrorDetail error;

    /**
     * UTC instant at which this response was produced by the server.
     * Always present. Use for logging and cache-busting.
     */
    private Instant timestamp;

    /**
     * The request URI that produced this response.
     * Present on error responses only — aids client-side error logging
     * without requiring the client to remember which URL it called.
     */
    private String path;

    // ─────────────────────────────────────────────────────────────────────────
    // Static factories — success
    // ─────────────────────────────────────────────────────────────────────────

    /**
     * Produces a success envelope with a payload but no summary message.
     * Use when the caller will wrap this in {@link ResponseEntity#ok(Object)}.
     *
     * @param data response payload (must not be null — use noContent() for empty)
     * @param <T>  payload type
     * @return success envelope
     */
    public static <T> BookingApiResponse<T> ok(T data) {
        return BookingApiResponse.<T>builder()
                .success(true)
                .data(data)
                .timestamp(Instant.now())
                .build();
    }

    /**
     * Produces a success envelope with a payload and a descriptive summary message.
     * Preferred for list/browse endpoints where a count summary helps clients
     * without requiring them to measure the array themselves.
     *
     * <pre>{@code
     * ApiResponse.ok(theatreList, "3 theatre(s) found with shows.")
     * }</pre>
     *
     * @param data    response payload
     * @param message human-readable summary
     * @param <T>     payload type
     * @return success envelope
     */
    public static <T> BookingApiResponse<T> ok(T data, String message) {
        return BookingApiResponse.<T>builder()
                .success(true)
                .message(message)
                .data(data)
                .timestamp(Instant.now())
                .build();
    }

    /**
     * Produces a success envelope wrapping a {@link PagedData} payload.
     * Use for any paginated endpoint.
     *
     * <pre>{@code
     * Page<MovieDto> page = movieService.browse(filters, pageable);
     * return ResponseEntity.ok(
     *     ApiResponse.paged(PagedData.from(page), page.getTotalElements() + " movies found.")
     * );
     * }</pre>
     *
     * @param paged   pre-built {@link PagedData}; use {@link PagedData#from(Page)}
     * @param message human-readable summary (e.g. "42 movie(s) found.")
     * @param <T>     element type inside the page
     * @return success envelope whose {@code data} field is a {@link PagedData}
     */
    public static <T> BookingApiResponse<PagedData<T>> paged(PagedData<T> paged, String message) {
        return BookingApiResponse.<PagedData<T>>builder()
                .success(true)
                .message(message)
                .data(paged)
                .timestamp(Instant.now())
                .build();
    }

    /**
     * Produces a success envelope with no payload and no message.
     * Use for void operations (e.g. DELETE that returns 204).
     *
     * @param <T> payload type (effectively {@code Void})
     * @return success envelope with null data
     */
    public static <T> BookingApiResponse<T> noContent() {
        return BookingApiResponse.<T>builder()
                .success(true)
                .timestamp(Instant.now())
                .build();
    }

    // ─────────────────────────────────────────────────────────────────────────
    // Static factories — error
    // ─────────────────────────────────────────────────────────────────────────

    /**
     * Produces an error envelope with full control over every field.
     * This is the primary factory used by
     * {@link com.xyz.cinebook.exception.GlobalExceptionHandler}.
     *
     * <pre>{@code
     * ApiResponse.error(HttpStatus.NOT_FOUND, "RESOURCE_NOT_FOUND",
     *                   "Show not found with id: 999", req.getRequestURI())
     * }</pre>
     *
     * @param httpStatus Spring HTTP status — sets both the numeric code and the
     *                   JSON {@code error.status} field
     * @param code       stable machine-readable error code that clients branch on
     *                   (e.g. "RESOURCE_NOT_FOUND", "VALIDATION_FAILED",
     *                   "SEAT_LOCK_FAILED"). Use SCREAMING_SNAKE_CASE.
     * @param message    human-readable description; may be shown to end users
     * @param path       the request URI that triggered this error
     * @param <T>        payload type (data will be null)
     * @return error envelope
     */
    public static <T> BookingApiResponse<T> error(HttpStatus httpStatus,
                                                  String code,
                                                  String message,
                                                  String path) {
        return BookingApiResponse.<T>builder()
                .success(false)
                .error(ErrorDetail.builder()
                        .status(httpStatus.value())
                        .code(code)
                        .message(message)
                        .build())
                .timestamp(Instant.now())
                .path(path)
                .build();
    }

    /**
     * Convenience overload — derives the {@code code} from the HTTP status name.
     * Use when you don't need a domain-specific error code.
     *
     * <pre>{@code
     * // Produces code = "INTERNAL_SERVER_ERROR"
     * ApiResponse.error(HttpStatus.INTERNAL_SERVER_ERROR,
     *                   "An unexpected error occurred.",
     *                   req.getRequestURI())
     * }</pre>
     *
     * @param httpStatus Spring HTTP status (code + name both derived from it)
     * @param message    human-readable description
     * @param path       request URI
     * @param <T>        payload type
     * @return error envelope
     */
    public static <T> BookingApiResponse<T> error(HttpStatus httpStatus, String message, String path) {
        return error(httpStatus, httpStatus.name(), message, path);
    }

}
