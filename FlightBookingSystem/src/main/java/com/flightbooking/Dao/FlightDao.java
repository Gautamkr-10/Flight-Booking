package com.flightbooking.Dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.flightbooking.Repository.FlightRepository;
import com.flightbooking.entity.Flight;

@Repository
public class FlightDao {

	@Autowired
	private FlightRepository flightRepository;

	public Flight addFlight(Flight flight) {

		return flightRepository.save(flight);

	}

	public List<Flight> getAllFlight() {
		return flightRepository.findAll();
	}

	public Optional<Flight> getFlightById(Integer id) {
		return flightRepository.findById(id);
	}

	public List<Flight> getFlightBySourceAndDestination(String source, String destination) {
		return flightRepository.getFlightBySourceAndDestination(source, destination);
	}

	public List<Flight> getFlightByAirline(String airline) {
		return flightRepository.findByAirline(airline);
	}

	public Flight updateFlight(Flight flight) {

		return flightRepository.save(flight);

	}
	public void deleteFlight(Flight flight) {
		flightRepository.delete(flight);
	}

}
