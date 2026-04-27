package com.movie.booking.model.dto;


import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Repository;


@Data
public class TheatreDto {

        // ── Theatre ────────────────────────

    private Long id;
    private String name;
    private String city;
    private String address;
    private String state;
    private String pincode;
    private Boolean isActive;
}
