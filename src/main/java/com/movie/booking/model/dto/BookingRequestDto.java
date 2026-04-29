package com.movie.booking.model.dto;

import lombok.Data;

import java.util.List;

@Data
public class BookingRequestDto {

    private Long userId;
    private Long showId;
    private List<Long> seatIds;
}
