package com.movie.booking.repository;

import com.movie.booking.model.entity.BookingSeat;
import com.movie.booking.model.entity.BookingStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface BookingRepository extends JpaRepository<BookingSeat,Long> {

    /**
     * Find a booking by Booking id and userId
     */
    Optional<BookingSeat> findByBookingIdAndUserId(Long bookingId, Long id);

    /**
     * Fetch booking for a given user
     * @param userId
     * @return
     */
    List<BookingSeat> findByUserId(Long userId);

    /**
     * Fetch all booking by show and status
     * @param showId
     * @param status
     * @return
     */
    List<BookingSeat> findByShowIdAndStatus(Long showId, BookingStatus status);

    /**
     * Fetch all bookings in a particular status
     * Useful for failed and pending payment scenarios
     * @param status
     * @return
     */
    List<BookingSeat> findByStatus(BookingStatus status);

}
