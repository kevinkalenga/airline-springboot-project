package com.phegon.PhegonAirline.dtos;

import com.phegon.PhegonAirline.enums.FlightStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CreateFlightRequest {
    //This id is important if you want to update a flight
    private Long id;

    private FlightStatus status;

    @NotBlank(message = "Flight number can not be blank")
    private String flightNumber;

    @NotBlank(message = "Departure airport IATA code can not be blank")
    private String departureAirportIataCode;

    @NotBlank(message = "Arrival airport IATA code can not be blank")
    private String arrivalAirportIataCode;

    @NotNull(message = "Departure time can not be null")
    private LocalDateTime departureTime;

    @NotNull(message = "Arrival time can not be null")
    private LocalDateTime arrivalTime;

    @NotNull(message = "Base price can not be null")
    @Positive(message = "Base price must be positive")
    private BigDecimal basePrice;

    //if you want to create a flight you need pilotId
    private Long pilotId;
}
