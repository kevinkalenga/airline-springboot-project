package com.phegon.PhegonAirline.dtos;

import com.phegon.PhegonAirline.entities.Flight;
import com.phegon.PhegonAirline.entities.User;
import com.phegon.PhegonAirline.enums.BookingStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.ArrayList;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BookingDTO {

    private Long id;


    private  String bookingReference;


    private UserDTO user;


    private FlightDTO flight;

    private LocalDateTime bookingDate;


    private BookingStatus status;


    private List<PassengerDTO> passengers;
}
