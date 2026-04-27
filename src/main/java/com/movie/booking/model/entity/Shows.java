package com.movie.booking.model.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Entity
@Table(name = "shows", indexes = {
        @Index(name = "idx_show_movie_date",    columnList = "movie_id,show_date"),
        @Index(name = "idx_show_theatre_date",  columnList = "theatre_id,show_date")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Shows {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // ── Associations (LAZY — loaded explicitly via JOIN FETCH in repo queries) ─

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "movie_id", nullable = false)
    private Movie movie;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "theatre_id", nullable = false)
    private Theatre theatre;

    // ── Scheduling ────────────────────────────────────────────────────────────

    @Column(nullable = false)
    private LocalDate showDate;

    @Column(nullable = false)
    private LocalTime startTime;

    @Column(nullable = false)
    private LocalTime endTime;

    /** Screen / auditorium name, e.g. "Screen 1", "IMAX", "4DX", "Gold". */
    private String screenName;

    // ── Inventory ─────────────────────────────────────────────────────────────

    @Column(nullable = false)
    private Integer totalSeats;

    /**
     * Current available seat count. Decremented atomically by
     * {@code ShowRepository.decrementAvailableSeats()} during booking,
     * and incremented by {@code incrementAvailableSeats()} on cancellation.
     */
    @Column(nullable = false)
    private Integer availableSeats;

    // ── Pricing ───────────────────────────────────────────────────────────────

    /** Published base price per seat before any discount. */
    @Column(nullable = false)
    private Double basePrice;

    // ── Status ────────────────────────────────────────────────────────────────

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ShowStatus status;

    /**
     * Lifecycle states of a show.
     *
     * <pre>
     *   SCHEDULED ──► HOUSEFULL   (when availableSeats reaches 0)
     *   SCHEDULED ──► CANCELLED   (theatre partner cancels)
     *   SCHEDULED ──► COMPLETED   (show date/time has passed)
     *   HOUSEFULL ──► SCHEDULED   (cancellation frees up seats)
     * </pre>
     */
    public enum ShowStatus {
        SCHEDULED,   // Active, seats available
        HOUSEFULL,   // Active, no seats available
        CANCELLED,   // Cancelled by theatre partner
        COMPLETED    // Show has ended
    }

    // ── Domain logic ──────────────────────────────────────────────────────────

    /**
     * Returns {@code true} if this show starts within the afternoon window
     * [afternoonStartHour, afternoonEndHour).
     *
     * <p>Used by the {@code OfferEngine} to decide whether to apply the
     * 20% afternoon discount. Boundary: 12:00 is afternoon, 17:00 is not.
     *
     * @param afternoonStartHour inclusive lower bound (typically 12)
     * @param afternoonEndHour   exclusive upper bound (typically 17)
     */
    public boolean isAfternoonShow(int afternoonStartHour, int afternoonEndHour) {
        int hour = startTime.getHour();
        return hour >= afternoonStartHour && hour < afternoonEndHour;
    }

    /**
     * Returns {@code true} if the show is in a state where tickets can
     * be purchased (either SCHEDULED with seats, or HOUSEFULL for waiting list logic).
     */
    public boolean isBookable() {
        return status == ShowStatus.SCHEDULED && availableSeats > 0;
    }

    /**
     * Occupancy percentage, rounded to one decimal place.
     * e.g. 210 available out of 300 total → 30.0% occupied.
     */
    public double occupancyPercent() {
        if (totalSeats == null || totalSeats == 0) return 0.0;
        double occupied = totalSeats - availableSeats;
        return Math.round((occupied / totalSeats) * 1000.0) / 10.0;
    }
}