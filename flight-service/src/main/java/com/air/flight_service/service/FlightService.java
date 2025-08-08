package com.air.flight_service.service;

import java.time.LocalDate;
import java.util.List;

import com.air.flight_service.DTO.FlightDTO;
import com.air.flight_service.beans.FlightResponse;

public interface FlightService {

	public String createFlight(FlightDTO dto);
	
	public List<FlightDTO> getAllFlights();
	
	public FlightDTO getFlightByFlightNumber(Integer flightNo);
	
	public String deleteFlight(Integer flightNo);
	
	public FlightDTO updateFlight(FlightDTO dto);
	
	public FlightResponse<List<FlightDTO>> getAvailableFlights(String origin, String destination, LocalDate date);
}
