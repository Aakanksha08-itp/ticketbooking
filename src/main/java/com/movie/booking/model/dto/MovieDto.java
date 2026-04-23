package com.movie.booking.model.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class MovieDto {

    private Long   id;
    private String title;

    /** Primary language, e.g. "Hindi", "Telugu", "English". */
    private String language;

    /** Genre tag, e.g. "Action", "Drama", "Horror Comedy". */
    private String genre;

    private String  description;
    private Integer durationMinutes;

    /**
     * CBFC certification: U, UA, A, or S.
     * Null when not yet rated.
     */
    private String certificateRating;

    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate releaseDate;

    /** CDN URL for the movie poster thumbnail. */
    private String posterUrl;

    /**
     * Aggregate audience rating on a 0.0–10.0 scale.
     * Null when no ratings have been submitted.
     */
    private Double rating;

    /** Convenience: "2h 45m" formatted from durationMinutes. */
    private String formattedDuration;

}
