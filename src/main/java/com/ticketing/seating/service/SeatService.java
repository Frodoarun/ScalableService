package com.ticketing.seating.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ticketing.seating.entity.Seat;
import com.ticketing.seating.repository.SeatRepository;

@Service
public class SeatService {

    private final SeatRepository repo;

    public SeatService(SeatRepository repo) {
        this.repo = repo;
    }

    public List<Seat> getSeats(Long eventId) {
        return repo.findByEventId(eventId);
    }

    @Transactional
    public void reserveSeats(List<Long> seatIds,String status) {
        List<Seat> seats = repo.findAllById(seatIds);

        for (Seat seat : seats) {
            if (!"AVAILABLE".equals(seat.getStatus())) {
                throw new RuntimeException("Seat not available");
            }
        }

        for (Seat seat : seats) {
            seat.setStatus(status);
           // seat.setOrderId(orderId);
         //   seat.setHoldExpiry(LocalDateTime.now().plusMinutes(15));
        }

        repo.saveAll(seats);
    }
    
    @Transactional
    public void releaseSeats(List<Long> seatIds,Long eventId) {

        List<Seat> seats = repo.findByEventIdAndSeatIds(eventId, seatIds);

        for (Seat seat : seats) {

            // Safety check: only release if HELD
            if (!"SOLD".equals(seat.getStatus())) {
                continue; // skip instead of failing
            }

            seat.setStatus("AVAILABLE");
            
        }

        repo.saveAll(seats);
    }
}
