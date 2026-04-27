package com.movie.booking.model.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.util.List;

@Entity
@Table(
        name = "theatres",
        indexes = {
                @Index(name = "idx_theatre_city",        columnList = "city"),
                @Index(name = "idx_theatre_city_active",  columnList = "city, is_active")
        }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString(exclude = "shows")
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@JsonIgnoreProperties(ignoreUnknown = true)
public class Theatre {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    private Long id;

    // ── Identity ──────────────────────────────────────────────────────────────

    @NotBlank
    @Column(nullable = false)
    private String name;

    // ── Location ──────────────────────────────────────────────────────────────

    /**
     * City the theatre is located in.
     * Used as the primary geographic filter for show browsing.
     * Values must be normalised (e.g. always "Mumbai", never "mumbai").
     */
    @NotBlank
    @Column(nullable = false)
    private String city;

    @Column(columnDefinition = "TEXT")
    private String address;

    private String state;

    @Column(length = 10)
    private String pincode;

    // ── Facilities ────────────────────────────────────────────────────────────

    /**
     * Comma-separated list of amenity tags shown on the browse screen.
     * e.g. "Parking, Food Court, IMAX, Wheelchair Access, 4DX"
     *
     * <p>For filterable amenities at scale, replace with a
     * {@code @ElementCollection} or a separate {@code TheatreAmenity} join table.
     *
    private String amenities;*/

    // ── Status ────────────────────────────────────────────────────────────────

    /**
     * Only active theatres are shown to customers.
     * Set to {@code false} during onboarding, partner suspension, or closure.
     */
    @Column(name = "is_active", nullable = false)
    private Boolean isActive = false;

    // ── Associations ──────────────────────────────────────────────────────────

    /**
     * All shows scheduled at this theatre.
     * Always LAZY — loaded only via explicit JOIN FETCH in repository queries.
     */
    @OneToMany(mappedBy = "theatre", fetch = FetchType.EAGER)
    private List<Shows> shows;

    // ── Domain helpers ────────────────────────────────────────────────────────

    /**
     * Returns {@code true} if the theatre is active and available to customers.
     */
    public boolean isOperational() {
        return Boolean.TRUE.equals(isActive);
    }
}
