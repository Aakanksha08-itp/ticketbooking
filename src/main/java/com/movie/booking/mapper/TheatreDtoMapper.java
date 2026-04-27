package com.movie.booking.mapper;

import com.movie.booking.model.dto.TheatreDto;
import com.movie.booking.model.entity.Theatre;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface TheatreDtoMapper {

    TheatreDto toDto(Theatre theatre);

    Theatre fromDto(TheatreDto theatreDto);

    List<TheatreDto> toDtoList(List<Theatre> theatres);

}
