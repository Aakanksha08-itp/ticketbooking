package com.movie.booking.repository;

import com.movie.booking.model.entity.Shows;
import com.movie.booking.model.entity.Theatre;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;


@Repository
public interface MovieShowRepository extends JpaRepository<Shows, Long> {

    @Query(value="select sh.id,sh.available_seats,sh.show_date,sh.screen_name,sh.total_seats,sh.end_time,sh.movie_id,sh.start_time,sh.theatre_id,sh.status, sh.base_price, t.id as theatreId,t.name,t.city,t.address,t.state,t.pincode,t.is_active from shows sh inner join theatres t on t.id = sh.theatre_id where  sh.movie_id=:movieId and t.city=:city and sh.show_date=:showDate order by t.name, sh.start_time", nativeQuery = true)
    List<Shows> findShowsByMovieSelected(@Param("movieId")Long movieId, @Param("city")String city, @Param("showDate")LocalDate showDate);
}
