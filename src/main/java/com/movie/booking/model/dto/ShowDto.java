package com.movie.booking.model.dto;

import com.movie.booking.model.entity.Movie;
import com.movie.booking.model.entity.Shows;
import com.movie.booking.model.entity.Theatre;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ShowDto {

    private Long showId;
    private LocalDate showDate;
    private Double basePrice;
    private Integer availableSeats;
    private LocalTime startTime;
    private LocalTime endTime;
    private String screenName;
    private Integer totalSeats;
}

