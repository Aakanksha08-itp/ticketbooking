package com.movie.booking.service;


import com.movie.booking.model.dto.BookingRequestDto;
import com.movie.booking.model.dto.BookingResponseDto;

public interface BookingService {

    BookingResponseDto bookTickets(BookingRequestDto bookingRequestDto);
}
