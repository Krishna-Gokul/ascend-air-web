package com.air.flight_service.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;

import com.air.flight_service.DTO.FlightDTO;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "flight")
public class Flight {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "flight_id")
	private Integer flightId;

	@Column(name = "flight_number", unique = true)
	private Integer flightNo;
	
	@Column(name = "flight_name")
	private String flightName;
	
	@Column(name = "flight_make")
	private String flightMake;
	
	@Column(name = "capacity")
	private Integer flightCapacity;
	
	@Column(name = "available_seats")
	private Integer availableSeats;
	
	@Column(name = "origin")
	private String flightOrigin;
	
	@Column(name = "destination")
	private String flightDestination;
	
	@Column(name = "flight_date")
	private LocalDate flightDate;
	
	@Column(name = "depature_time")
	private LocalDateTime depatureTime;
	
	@Column(name = "arrival_time")
	private LocalDateTime arrivalTime;
	
	/** converts Flight entity to DTO */
	public static FlightDTO generateDTO(Flight fl) {
		return FlightDTO.builder()
				.flightNo(fl.getFlightNo())
				.flightName(fl.getFlightName())
				.flightMake(fl.getFlightMake())
				.flightCapacity(fl.getFlightCapacity())
				.flightOrigin(fl.getFlightOrigin())
				.flightDestination(fl.getFlightDestination())
				.depatureTime(fl.getDepatureTime())
				.arrivalTime(fl.getArrivalTime())
				.flightDate(fl.getFlightDate())
				.availableSeats(fl.getAvailableSeats())
				.build();
	}
}
