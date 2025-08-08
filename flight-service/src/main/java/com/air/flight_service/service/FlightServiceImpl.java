package com.air.flight_service.service;


import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;

import com.air.flight_service.DTO.FlightDTO;
import com.air.flight_service.beans.FlightResponse;
import com.air.flight_service.entity.Flight;
import com.air.flight_service.repo.FlightRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class FlightServiceImpl implements FlightService {

	private final FlightRepository flightRepo;
	
	@Override
	public String createFlight(FlightDTO dto) {
		if(null == dto) {
			return "DTO is null, in create flight";
		}
		Flight newFlight = Flight.builder()
								.flightNo(dto.getFlightNo())
								.flightName(dto.getFlightName())
								.flightMake(dto.getFlightMake())
								.flightCapacity(dto.getFlightCapacity())
								.flightOrigin(dto.getFlightOrigin())
								.availableSeats(dto.getAvailableSeats())
								.flightDestination(dto.getFlightDestination())
								.depatureTime(dto.getDepatureTime())
								.arrivalTime(dto.getArrivalTime())
								.build();
		flightRepo.save(newFlight);
		return "create Flight success! with FlightId " + newFlight.getFlightId();
	}


	@Override
	public List<FlightDTO> getAllFlights() {
		List<Flight> list =  flightRepo.findAll();
		List<FlightDTO> dtoList = list.stream().map(flight -> Flight.generateDTO(flight)).collect(Collectors.toList());
		return dtoList;
	}


	@Override
	public FlightDTO getFlightByFlightNumber(Integer flightNo) {
		Optional<Flight> opt = flightRepo.findById(flightNo);
		if(opt.isEmpty()) {
			return null;
		}
		Flight flight = opt.get();
		return Flight.generateDTO(flight);
	}


	@Override
	public String deleteFlight(Integer flightNo) {
		flightRepo.deleteById(flightNo);
		return "successfully deleted the flight!";
	}


	@Override
	public FlightDTO updateFlight(FlightDTO dto) {
		Optional<Flight> opt = flightRepo.findById(dto.getFlightNo());
		if(opt.isEmpty()) {
			return null;
		}
		Flight flight = opt.get();
		return Flight.generateDTO(flight);
	}


	@Override
	public FlightResponse<List<FlightDTO>> getAvailableFlights(String origin, String destination, LocalDate date) {
		FlightResponse response = FlightResponse.<List<FlightDTO>>builder().status("FAILURE").statusCode("500").build();

		if (!StringUtils.hasLength(destination) || !StringUtils.hasLength(origin)) {
			response.setMessage("Origin and Destination should not be Empty");
			return response;
		}
		if (LocalDate.now().isAfter(date)) {
			response.setMessage("Selected date should not be a past date");
			return response;
		}

		try {
			List<Flight> flights = flightRepo.findByFlightOriginAndFlightDestinationAndFlightDate(origin, destination,
					date);
			if (CollectionUtils.isEmpty(flights)) {
				response.setMessage("No Flights available for given parameters!");
				return response;
			}
			List<FlightDTO> flightList = flights.stream().map(Flight::generateDTO).collect(Collectors.toList());
			return response.<List<FlightDTO>>builder().statusCode("200").status("SUCCESS")
					.message("Flights found for the given parameters!!").data(flightList).build();
		} catch (Exception ex) {
			response.setMessage(ex.getMessage());
			return response;
		}
	}
	
}
