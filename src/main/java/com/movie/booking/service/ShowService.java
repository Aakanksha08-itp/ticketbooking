package com.movie.booking.service;

import com.movie.booking.model.dto.TheatreDto;
import com.movie.booking.model.entity.Theatre;
import io.swagger.v3.oas.annotations.servers.Server;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public interface ShowService {

    List<TheatreDto> getTheatresByShowsSelected(long movieId, String city, LocalDate showDate);
}
