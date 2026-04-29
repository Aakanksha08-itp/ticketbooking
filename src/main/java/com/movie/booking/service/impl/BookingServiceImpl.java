package com.movie.booking.service.impl;

import com.movie.booking.model.dto.BookingRequestDto;
import com.movie.booking.model.dto.BookingResponseDto;
import com.movie.booking.model.entity.BookingSeat;
import com.movie.booking.model.entity.BookingStatus;
import com.movie.booking.model.entity.ShowSeat;
import com.movie.booking.repository.BookingRepository;
import com.movie.booking.repository.ShowSeatRepository;
import com.movie.booking.service.BookingService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BookingServiceImpl implements BookingService {

    private final ShowSeatRepository showSeatRepository;
    private final BookingRepository bookingRepository;

    @Override
    @Transactional
    public BookingResponseDto bookTickets(BookingRequestDto bookingRequestDto) {
        //Lock Seats
        List<ShowSeat> seats =
                showSeatRepository.lockAvailableSeats(bookingRequestDto.getShowId(),bookingRequestDto.getSeatIds());
        if(seats.size()!=bookingRequestDto.getSeatIds().size()){
            throw new RuntimeException("One or more seats already booked");
        }

        // Mark seats as booked
        seats.forEach(seat ->
            seat.setStatus(ShowSeat.SeatStatus.BOOKED)
        );

        //Create Booking

        BookingSeat bookingSeat = new BookingSeat();
        bookingSeat.setUserId(bookingRequestDto.getUserId());
        bookingSeat.setShow(seats.get(0).getShow());
        bookingSeat.setStatus(BookingStatus.CONFIRMED);
        bookingSeat.setCreatedAt(LocalDateTime.now());
        bookingRepository.save(bookingSeat);
        return new BookingResponseDto(bookingSeat.getBookingId(),bookingSeat.getStatus());

    }
}
