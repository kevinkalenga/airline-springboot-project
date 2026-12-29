package com.phegon.PhegonAirline.repo;

import com.phegon.PhegonAirline.entities.Airport;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AirportRepo extends JpaRepository<Airport, Long> {


    Optional<Airport> findByIataCode(String iataCode);
}
