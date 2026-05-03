package com.ticketing.seating.dto;

import lombok.Data;
import java.util.List;

@Data
public class ReserveRequest {
    private Long eventId;
    private List<Long> seatIds;
    private String status;
    
	public Long getEventId() {
		return eventId;
	}
	public void setEventId(Long eventId) {
		this.eventId = eventId;
	}
	public List<Long> getSeatIds() {
		return seatIds;
	}
	public void setSeatIds(List<Long> seatIds) {
		this.seatIds = seatIds;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	
    
    
    
}
