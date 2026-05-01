package com.flightbooking.Services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import com.flightbooking.Dao.FlightDao;
import com.flightbooking.dto.ResponseStructure;
import com.flightbooking.entity.Flight;
import com.flightbooking.exception.FlightNotFoundException;
import com.flightbooking.exception.IdNotFoundException;

@Service
public class FlightServices {

	@Autowired
	private FlightDao flightDao;

	public ResponseEntity<ResponseStructure<Flight>> addFlights(Flight flight) {

		ResponseStructure<Flight> response = new ResponseStructure<Flight>();
		response.setStatusCode(HttpStatus.CREATED.value());
		response.setMessage("Booking Success");
		response.setData(flightDao.addFlight(flight));
		return new ResponseEntity<ResponseStructure<Flight>>(response, HttpStatus.CREATED);
	}

// FETCH ALL RECORDS
	public ResponseEntity<ResponseStructure<List<Flight>>> getAllFlights() {

		ResponseStructure<List<Flight>> response = new ResponseStructure<>();
		if (!flightDao.getAllFlight().isEmpty()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Booking Success");
			response.setData(flightDao.getAllFlight());
			return new ResponseEntity<ResponseStructure<List<Flight>>>(response, HttpStatus.OK);
		} else {
			throw new FlightNotFoundException("No flight record is present");
		}
	}

//	FETCH RECORD BY ID
	public ResponseEntity<ResponseStructure<Flight>> getFlightById(Integer id) {
		ResponseStructure<Flight> response = new ResponseStructure<Flight>();

		Optional<Flight> opt = flightDao.getFlightById(id);
		if (!opt.isEmpty()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Booking Success");
			response.setData(opt.get());
			return new ResponseEntity<ResponseStructure<Flight>>(response, HttpStatus.CREATED);
		} else {
			throw new IdNotFoundException("Id not found since Flight does not exist");
		}
	}

//	GET FLIGHT BY SOURCE AND DESTINATION
	public ResponseEntity<ResponseStructure<List<Flight>>> getFlightBySourceAndDestination(String source,
			String destination) {
		ResponseStructure<List<Flight>> response = new ResponseStructure<List<Flight>>();
		List<Flight> flight = flightDao.getFlightBySourceAndDestination(source, destination);
		if (!flight.isEmpty()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Flight got by source and destination");
			response.setData(flight);
			return new ResponseEntity<ResponseStructure<List<Flight>>>(response, HttpStatus.CREATED);
		} else {
			throw new FlightNotFoundException("flight does not found");
		}

	}

// GET FLIGHT BY AIRLINE
	public ResponseEntity<ResponseStructure<List<Flight>>> getFlightByAirline(String airline) {
		ResponseStructure<List<Flight>> response = new ResponseStructure<List<Flight>>();
		List<Flight> flight = flightDao.getFlightByAirline(airline);
		if (!flight.isEmpty()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Flight got by airline");
			response.setData(flight);
			return new ResponseEntity<ResponseStructure<List<Flight>>>(response, HttpStatus.OK);
		} else {
			throw new FlightNotFoundException("flight does not found through airline");
		}
	}

// UPDATE FLIGHT
	public ResponseEntity<ResponseStructure<Flight>> updateFlight(Flight flight) {
		ResponseStructure<Flight> response = new ResponseStructure<Flight>();
		if (flight.getId() == null) {
			response.setMessage("Id must be passed to update flight");
			response.setStatusCode(HttpStatus.NOT_FOUND.value());
			throw new FlightNotFoundException("Flight not found sice id is null");
		}
		Optional<Flight> opt = flightDao.getFlightById(flight.getId());
		if (!opt.isEmpty()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("flight for id " + flight.getId() + "updated");
			response.setData(flightDao.updateFlight(flight));
			return new ResponseEntity<ResponseStructure<Flight>>(response, HttpStatus.OK);
		} else {
			throw new FlightNotFoundException("flight data can be updated");
		}

	}

//	
	public ResponseEntity<ResponseStructure<String>> deleteFlight(Integer id) {
		ResponseStructure<String> response = new ResponseStructure<String>();
		Optional<Flight> opt = flightDao.getFlightById(id);
		if (!opt.isEmpty()) {
			flightDao.deleteFlight(opt.get());
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("flight deleted Success");
			response.setData("Deleted");
			return new ResponseEntity<ResponseStructure<String>>(response, HttpStatus.OK);
		} else {
			throw new IdNotFoundException("Id not found to delete");
		}

	}
}
