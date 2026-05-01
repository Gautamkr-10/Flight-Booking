package com.flightbooking.Dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.AbstractPageRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;

import com.flightbooking.Repository.PassengerRepository;
import com.flightbooking.entity.Passenger;

@Repository
public class PassengerDao {

	@Autowired
	private PassengerRepository passengerRepository;

	public Passenger addPassenger(Passenger passenger) {
		return passengerRepository.save(passenger);
	}

	public List<Passenger> getAllPassenger() {
		return passengerRepository.findAll();
	}

	public Optional<Passenger> getPassengerById(Integer id) {
		return passengerRepository.findById(id);
	}

	public Passenger updatePassenger(Passenger passenger) {
		return passengerRepository.save(passenger);
	}

	public List<Passenger> getPassengerByContactNumber(long contactNumber) {
		return passengerRepository.findByContactNumber(contactNumber);
	}

	public Page<Passenger> getPassengerByPaginationAndSorting(int pageNo, int pageSize, String field) {
		return passengerRepository.findAll(PageRequest.of(pageNo, pageSize, Sort.by(field).ascending()));
	}

}
