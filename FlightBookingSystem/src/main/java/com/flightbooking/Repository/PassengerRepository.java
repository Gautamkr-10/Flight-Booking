package com.flightbooking.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.flightbooking.entity.Passenger;

public interface PassengerRepository extends JpaRepository<Passenger, Integer>{

	public List<Passenger> findByContactNumber(long contactNumber);
}
