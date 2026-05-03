package com.ticketing.seating.repository;

import com.ticketing.seating.entity.Seat;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface SeatRepository extends JpaRepository<Seat, Long> {
    List<Seat> findByEventId(Long eventId);
    
    @Query("SELECT s FROM Seat s WHERE s.eventId = :eventId AND s.seatId IN :seatIds")
    List<Seat> findByEventIdAndSeatIds(Long eventId, List<Long> seatIds);
}
