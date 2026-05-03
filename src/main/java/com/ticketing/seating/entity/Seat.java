package com.ticketing.seating.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Table(name = "seats")
@Data
public class Seat {

    @Id
    @Column(name = "SEAT_ID")
    private Long seatId;

    @Column(name = "EVENT_ID")
    private Long eventId;

    @Column(name = "LABEL")
    private String seatNumber;
    
    @Column(name = "SECTION")
    private String section;
    
    @Column(name = "PRICE")
    private Double price;

    @Column(name = "STATUS")
    private String status;
    
    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Version
    private Integer version;

	public Long getSeatId() {
		return seatId;
	}

	public Long getEventId() {
		return eventId;
	}

	public String getSeatNumber() {
		return seatNumber;
	}

	public String getSection() {
		return section;
	}

	public Double getPrice() {
		return price;
	}

	public String getStatus() {
		return status;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public Integer getVersion() {
		return version;
	}

	public void setSeatId(Long seatId) {
		this.seatId = seatId;
	}

	public void setEventId(Long eventId) {
		this.eventId = eventId;
	}

	public void setSeatNumber(String seatNumber) {
		this.seatNumber = seatNumber;
	}

	public void setSection(String section) {
		this.section = section;
	}

	public void setPrice(Double price) {
		this.price = price;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

	public void setVersion(Integer version) {
		this.version = version;
	}
    
    
    
    
}
