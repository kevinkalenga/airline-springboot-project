package com.phegon.PhegonAirline.repo;

import com.phegon.PhegonAirline.entities.Passenger;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PassengerRepo extends JpaRepository<Passenger, Long> {
}
