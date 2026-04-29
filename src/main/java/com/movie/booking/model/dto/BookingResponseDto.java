package com.movie.booking.model.dto;

import com.movie.booking.model.entity.BookingStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class BookingResponseDto {

    private Long bookingId;
    private BookingStatus status;
}
