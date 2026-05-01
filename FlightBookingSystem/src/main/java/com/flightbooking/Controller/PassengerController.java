package com.flightbooking.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.flightbooking.Services.PassengerServices;
import com.flightbooking.dto.ResponseStructure;
import com.flightbooking.entity.Passenger;

@RestController
@RequestMapping("/passenger")
public class PassengerController {

	@Autowired
	private PassengerServices passengerServices;

	@PostMapping
	public ResponseEntity<ResponseStructure<Passenger>> addPassenger(@RequestBody Passenger passenger) {
		return passengerServices.addPassengers(passenger);
	}

	@GetMapping("/allpassengers")
	public ResponseEntity<ResponseStructure<List<Passenger>>> getAllPassenger() {
		return passengerServices.getAllPassenger();
	}

	@GetMapping("/pid/{id}")
	public ResponseEntity<ResponseStructure<Passenger>> getPassengerById(@PathVariable Integer id) {
		return passengerServices.getPassengerById(id);
	}

	@PutMapping
	public ResponseEntity<ResponseStructure<Passenger>> updatePassenger(@RequestBody Passenger passenger) {
		return passengerServices.updatePassenger(passenger);
	}

	@GetMapping("/contact/{ContactNumber}")
	public ResponseEntity<ResponseStructure<List<Passenger>>> getPassengerByContactNumber(
			@PathVariable Long ContactNumber) {
		return passengerServices.getPassengerByContactNumber(ContactNumber);
	}

	@GetMapping("/pagination/{pageNo}/{pageSize}/{field}")
	public ResponseEntity<ResponseStructure<Page<Passenger>>> getPassengerByPaginationAndSorting(
			@PathVariable int pageNo, @PathVariable int pageSize, @PathVariable String field) {
		return passengerServices.getPassengerByPaginationAndSorting(pageNo, pageSize, field);
	}

}
