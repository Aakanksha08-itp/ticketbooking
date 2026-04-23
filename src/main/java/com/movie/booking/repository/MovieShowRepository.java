package com.movie.booking.repository;

import com.movie.booking.model.dto.TheatreDto;
import com.movie.booking.model.entity.Shows;
import com.movie.booking.model.entity.Theatre;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;


public interface MovieShowRepository extends JpaRepository<Shows, Long> {

    @Query(value="select distinct t.id as id,t.name as name,t.city as city, t.address as address, t.state as state, t.pincode as pincode, t.is_active as isActive from theatres t join shows s on s.theatre_id = t.id join movies m on s.movie_id= m.id where s.movie_id=:movieId and t.city=:city and s.show_date=:showDate",nativeQuery = true)
    List<Theatre> findTheatersByMovieSelected(@Param("movieId")Long movieId, @Param("city")String city, @Param("showDate")LocalDate showDate);
}
