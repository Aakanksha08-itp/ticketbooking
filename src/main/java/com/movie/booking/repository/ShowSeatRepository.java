package com.movie.booking.repository;

import com.movie.booking.model.entity.ShowSeat;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ShowSeatRepository extends JpaRepository<ShowSeat, Long> {

    @Query(value=
            "select s.id,s.seat_id,s.show_id,s.status from show_seat s where s.show_id =:showId AND s.seat_id IN (:seatIds) AND s.status ='AVAILABLE' for update", nativeQuery=true)
    List<ShowSeat> lockAvailableSeats(
            Long showId, List<Long> seatIds);
}
