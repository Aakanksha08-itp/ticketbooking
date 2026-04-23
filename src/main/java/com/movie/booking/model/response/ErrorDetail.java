package com.movie.booking.model.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ErrorDetail {

    /**
     * HTTP status code mirrored in the body.
     * Useful for clients that log only the response body, not the HTTP status line.
     */
    private int status;

    /**
     * Stable machine-readable error identifier.
     * SCREAMING_SNAKE_CASE. Never changes across releases for a given error
     * condition, even if {@link #message} is reworded.
     */
    private String code;

    /**
     * Human-readable error description.
     * Safe to display in a UI toast or error dialog.
     */
    private String message;
}
