package com.movie.booking.model.dto;


import com.fasterxml.jackson.annotation.JsonInclude;
import com.movie.booking.model.entity.Shows;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;


@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class TheatreDto {

        // ── Theatre ────────────────────────

    private Long theatreId;
    private String theatreName;
    private String city;
    private String address;
    private String state;
    private String pincode;
    private Boolean isActive;
    private List<ShowDto> shows;

}
