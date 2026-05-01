package com.flightbooking.Services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import com.flightbooking.Dao.PassengerDao;
import com.flightbooking.dto.ResponseStructure;
import com.flightbooking.entity.Passenger;
import com.flightbooking.exception.PassengerIdNotFoundException;
import com.flightbooking.exception.PassengerNotFoundException;

@Service
public class PassengerServices {

	@Autowired
	private PassengerDao passengerDao;

	public ResponseEntity<ResponseStructure<Passenger>> addPassengers(Passenger passenger) {

		ResponseStructure<Passenger> response = new ResponseStructure<Passenger>();
		response.setStatusCode(HttpStatus.CREATED.value());
		response.setMessage("Booking Success");
		response.setData(passengerDao.addPassenger(passenger));
		return new ResponseEntity<ResponseStructure<Passenger>>(response, HttpStatus.CREATED);
	}

	public ResponseEntity<ResponseStructure<List<Passenger>>> getAllPassenger() {

		ResponseStructure<List<Passenger>> response = new ResponseStructure<List<Passenger>>();
		if (!passengerDao.getAllPassenger().isEmpty()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Found all passenger");
			response.setData(passengerDao.getAllPassenger());
			return new ResponseEntity<ResponseStructure<List<Passenger>>>(response, HttpStatus.CREATED);
		} else {
			throw new PassengerNotFoundException("Passenge does not exist");
		}

	}

	public ResponseEntity<ResponseStructure<Passenger>> getPassengerById(Integer id) {
		ResponseStructure<Passenger> response = new ResponseStructure<Passenger>();
		Optional<Passenger> opt = passengerDao.getPassengerById(id);
		if (!opt.isEmpty()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Passenger found by id");
			response.setData(opt.get());
			return new ResponseEntity<ResponseStructure<Passenger>>(response, HttpStatus.OK);
		} else {
			throw new PassengerIdNotFoundException("Passenge not found since id does not exist");
		}
	}

	public ResponseEntity<ResponseStructure<Passenger>> updatePassenger(Passenger passenger) {
		ResponseStructure<Passenger> response = new ResponseStructure<Passenger>();
		if (passenger.getId() == null) {
			response.setStatusCode(HttpStatus.NOT_FOUND.value());
			response.setMessage("Passenger cant be update id is null");
			throw new PassengerNotFoundException("Passenger doest not exist");
		}
		Optional<Passenger> opt = passengerDao.getPassengerById(passenger.getId());
		if (!opt.isEmpty()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Passenger updated");
			response.setData(passengerDao.updatePassenger(passenger));
			return new ResponseEntity<ResponseStructure<Passenger>>(response, HttpStatus.OK);
		} else {
			throw new PassengerNotFoundException("Passenger not found since it can't be updated");
		}
	}

	public ResponseEntity<ResponseStructure<List<Passenger>>> getPassengerByContactNumber(Long ContactNumber) {
		ResponseStructure<List<Passenger>> response = new ResponseStructure<List<Passenger>>();

		List<Passenger> passenger = passengerDao.getPassengerByContactNumber(ContactNumber);
		if (passenger.size()<=0) {
			throw new PassengerNotFoundException("Passenger does not exist for contact number: " + ContactNumber);
		}
		
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Passenger found by contact number");
		response.setData(passenger);
		return new ResponseEntity<ResponseStructure<List<Passenger>>>(response, HttpStatus.OK);
		
	}

	public ResponseEntity<ResponseStructure<Page<Passenger>>> getPassengerByPaginationAndSorting(int pageNo,
			int pageSize, String field) {
		ResponseStructure<Page<Passenger>> response = new ResponseStructure<Page<Passenger>>();
		Page<Passenger> page = passengerDao.getPassengerByPaginationAndSorting(pageNo, pageSize, field);
		if (!page.isEmpty()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Passenger found by pagination and sorting");
			response.setData(page);
			return new ResponseEntity<ResponseStructure<Page<Passenger>>>(response, HttpStatus.OK);
		} else {
			throw new PassengerNotFoundException("Passenge not found by pagination and sorting");
		}

	}

}
