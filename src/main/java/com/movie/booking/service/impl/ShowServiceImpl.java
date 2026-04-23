package com.movie.booking.service.impl;

import com.movie.booking.exception.ResourceNotFoundException;
import com.movie.booking.model.dto.TheatreDto;
import com.movie.booking.model.entity.Movie;
import com.movie.booking.model.entity.Theatre;
import com.movie.booking.repository.MovieRepository;
import com.movie.booking.repository.MovieShowRepository;
import com.movie.booking.service.ShowService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ShowServiceImpl implements ShowService {

    private final MovieShowRepository movieShowRepository;
    private final MovieRepository movieRepository;
    @Override
    public List<Theatre> getTheatresByShowsSelected(long movieId, String city, LocalDate showDate) {

        LocalDate targetDate = (showDate != null) ? showDate : LocalDate.now();

        // Step 1 — validate the movie exists before querying shows
        Movie movie = movieRepository.findById(movieId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Movie not found with id: " + movieId));
        List<Theatre> theatres = movieShowRepository.findTheatersByMovieSelected(movieId, city, targetDate);

        return List.of();
    }
}
