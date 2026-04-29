package com.movie.booking.controller;

import com.movie.booking.model.dto.BookingRequestDto;
import com.movie.booking.model.dto.BookingResponseDto;
import com.movie.booking.model.dto.TheatreDto;
import com.movie.booking.model.entity.BookingStatus;
import com.movie.booking.model.response.BookingApiResponse;
import com.movie.booking.service.BookingService;
import com.movie.booking.service.ShowService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/v1/movies")
@RequiredArgsConstructor
public class MovieTheaterShowController {

    private final ShowService showService;

    private final BookingService bookingService;

    /**
     * READ SCENARIO 1 — Browse theatres currently running the show (movie selected) in the town,
     * including show timing by a chosen date.
     *
     * GET /api/v1/shows?movieId=1&city=Mumbai&date=2025-08-10
     */

    @GetMapping("/{movieId}/shows")
    @Operation(
            summary = "Browse theatres running a movie in a city",
            description = """
            Returns all active theatres in the specified city that are showing the selected movie,
            grouped with their show timings for the chosen date.
            If no date is provided, defaults to today.
            Each show includes available seats, base price, effective price after applicable discounts,
            and the list of applicable offer types.
            """
    )
    public ResponseEntity<BookingApiResponse<List<TheatreDto>>> getMovieShowsByTheatre(
            @Parameter(description = "Movie ID to browse", required = true)
            @PathVariable Long movieId,

            @Parameter(description = "City to search theatres in", required = true)
            @RequestParam String city,

            @Parameter(description = "Show date (yyyy-MM-dd). Defaults to today if omitted.")
            @RequestParam(required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date
    ) {
        List<TheatreDto> theatreList = showService.getTheatresByShowsSelected(movieId, city, date);
        String message = theatreList.isEmpty()
                ? "No shows found for the selected movie, city, and date."
                : theatreList.size() + " theatre(s) found with shows.";
        return ResponseEntity.ok(BookingApiResponse.ok(theatreList, message));
    }

    /**
     * Get full detail for a single show (seat map, pricing, all offers).
     *
     * GET /api/v1/shows/{showId}
     *//*
    @GetMapping("/{showId}")
    @Operation(
            summary = "Get show detail by ID",
            description = "Returns complete show detail including movie info, theatre, seat availability, " +
                    "base price, effective price, and all applicable offers."
    )
    public ResponseEntity<ApiResponse<ShowDto>> getShowDetail(
            @Parameter(description = "Show ID", required = true)
            @PathVariable @Min(1) Long showId
    ) {
        return ResponseEntity.ok(ApiResponse.ok(showService.getShowDetail(showId)));
    }

    *//**
     * Get all shows for a specific theatre on a date.
     *
     * GET /api/v1/shows/theatre/{theatreId}?date=2025-08-10
     *//*
    @GetMapping("/theatre/{theatreId}")
    @Operation(
            summary = "Get all shows for a theatre on a given date",
            description = "Returns every non-cancelled show at the specified theatre for the given date, " +
                    "ordered by start time."
    )
    public ResponseEntity<ApiResponse<List<ShowDto>>> getShowsByTheatre(
            @PathVariable @Min(1) Long theatreId,

            @RequestParam(required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date
    ) {
        List<ShowDto> shows = showService.getShowsByTheatreAndDate(theatreId, date);
        return ResponseEntity.ok(ApiResponse.ok(shows,
                shows.size() + " show(s) found for theatre on " + (date != null ? date : "today")));
    }*/

    @PostMapping("/bookTickets")
    public ResponseEntity<BookingApiResponse<BookingResponseDto>> bookTickets(
            @RequestBody BookingRequestDto bookingRequestDto){

        BookingResponseDto bookingResponse = bookingService.bookTickets(bookingRequestDto);
        String message = bookingResponse.getStatus().equals(BookingStatus.CONFIRMED)?
                "Ticket booked successfully":"Ticket booking failed";
        return ResponseEntity.ok(BookingApiResponse.ok(bookingResponse,message));

    }

}
