package com.flightbooking.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.flightbooking.Services.FlightServices;
import com.flightbooking.dto.ResponseStructure;
import com.flightbooking.entity.Flight;

@RestController
@RequestMapping("/flight")
public class FlightController {

	@Autowired
	private FlightServices flightServices;

	@PostMapping
	public ResponseEntity<ResponseStructure<Flight>> addFlight(@RequestBody Flight flight) {

		return flightServices.addFlights(flight);
	}

	@GetMapping("/all")
	public ResponseEntity<ResponseStructure<List<Flight>>> getAllFlights() {
		return flightServices.getAllFlights();
	}

	@GetMapping("{id}")
	public ResponseEntity<ResponseStructure<Flight>> getFlightById(@PathVariable Integer id) {
		return flightServices.getFlightById(id);
	}

	@GetMapping("{source}/{destination}")
	public ResponseEntity<ResponseStructure<List<Flight>>> getFlightBySourceAndDestination(@PathVariable String source,
			@PathVariable String destination) {
		return flightServices.getFlightBySourceAndDestination(source, destination);
	}

	@GetMapping("/airline/{airline}")
	public ResponseEntity<ResponseStructure<List<Flight>>> getFlightByAirline(@PathVariable String airline) {
		return flightServices.getFlightByAirline(airline);
	}

	@PutMapping
	public ResponseEntity<ResponseStructure<Flight>> updateFlight(@RequestBody Flight flight) {
		return flightServices.updateFlight(flight);
	}
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<ResponseStructure<String>> deleteFlight(@PathVariable Integer id){
		return flightServices.deleteFlight(id);
	}
}
