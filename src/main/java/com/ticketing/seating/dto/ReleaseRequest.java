package com.ticketing.seating.dto;

import lombok.Data;
import java.util.List;

@Data
public class ReleaseRequest {
    private List<Long> seatIds;
    private Long eventId;

	public List<Long> getSeatIds() {
		return seatIds;
	}

	public void setSeatIds(List<Long> seatIds) {
		this.seatIds = seatIds;
	}

	public Long getEventId() {
		return eventId;
	}

	public void setEventId(Long eventId) {
		this.eventId = eventId;
	}
 
    
    
}