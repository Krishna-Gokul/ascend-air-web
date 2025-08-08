package com.air.flight_service.beans;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FlightResponse<T> {
	
	private String statusCode;
	
	private String status;
	
	private String message;
	
	private T data;

}
