package com.movie.booking.model.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.*;
import org.springframework.boot.actuate.endpoint.Show;

import java.time.LocalDate;
import java.util.List;

@Entity
@Table(
        name = "movies",
        indexes = {
                @Index(name = "idx_movie_language", columnList = "language"),
                @Index(name = "idx_movie_genre",    columnList = "genre"),
                @Index(name = "idx_movie_release",  columnList = "release_date")
        }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString(exclude = "shows")
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Movie {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    private Long id;

    // ── Core metadata ─────────────────────────────────────────────────────────

    @NotBlank
    @Column(nullable = false)
    private String title;

    /**
     * Primary language of the film, e.g. "Hindi", "Telugu", "English", "Tamil".
     * Used as a browse filter on the customer-facing catalogue.
     */
    @NotBlank
    @Column(nullable = false)
    private String language;

    /**
     * Genre tag, e.g. "Action", "Drama", "Horror Comedy", "Thriller".
     * Single-value for simplicity; extend to a @ManyToMany join table
     * when multi-genre support is required.
     */
    @NotBlank
    @Column(nullable = false)
    private String genre;

    @Column(columnDefinition = "TEXT")
    private String description;

    /** Runtime in minutes. */
    @Positive
    private Integer durationMinutes;

    /**
     * Central Board of Film Certification (CBFC) rating.
     * Allowed values: U, UA, A, S.
     */
    @Column(length = 4)
    private String certificateRating;

    @Column(name = "release_date")
    private LocalDate releaseDate;

    /** URL to the movie poster image served via CDN. */
    private String posterUrl;

    /**
     * Aggregate audience rating on a 0.0–10.0 scale.
     * Updated asynchronously by the ratings service.
     */
    @DecimalMin("0.0") @DecimalMax("10.0")
    private Double rating;

    // ── Associations ──────────────────────────────────────────────────────────

    /**
     * All shows scheduled for this movie across all theatres.
     * Always LAZY — never accessed without an explicit JOIN FETCH.
     */
    @OneToMany(mappedBy = "movie", fetch = FetchType.EAGER)
    private List<Shows> shows;

    // ── Domain helpers ────────────────────────────────────────────────────────

    /** Returns {@code true} if the movie has been released on or before today. */
    public boolean isReleased() {
        return releaseDate != null && !releaseDate.isAfter(LocalDate.now());
    }

    /** Returns the runtime formatted as "2h 45m". */
    public String formattedDuration() {
        if (durationMinutes == null) return "N/A";
        return (durationMinutes / 60) + "h " + (durationMinutes % 60) + "m";
    }
}
