package com.ticketing.seating.controller;

import com.ticketing.seating.dto.ReleaseRequest;
import com.ticketing.seating.dto.ReserveRequest;
import com.ticketing.seating.entity.Seat;
import com.ticketing.seating.service.SeatService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/seats")
public class SeatController {

	@Autowired
    private final SeatService service;

    public SeatController(SeatService service) {
        this.service = service;
    }

    @GetMapping
    public List<Seat> getSeats(@RequestParam Long eventId) {
        return service.getSeats(eventId);
    }

    @PostMapping("/reserve")
	public ResponseEntity<String> reserve(@RequestBody ReserveRequest req) {
		try {
			service.reserveSeats(req.getSeatIds(), req.getStatus());
			return ResponseEntity.ok("Seats reserved");
		}
		catch (RuntimeException e) {
			return ResponseEntity.badRequest().body("Seats not available");
		}
		catch (Exception e) {
			return ResponseEntity.internalServerError().body("Something went wrong. Please try after sometime");
		}

	}
    
    @PostMapping("/release")
    public String release(@RequestBody ReleaseRequest req) {

        service.releaseSeats(req.getSeatIds(),req.getEventId());

        return "Seats released";
    }
}
