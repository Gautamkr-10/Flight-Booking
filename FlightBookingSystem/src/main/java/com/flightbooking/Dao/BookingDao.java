package com.flightbooking.Dao;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.flightbooking.Repository.BookingRepository;
import com.flightbooking.entity.Booking;
import com.flightbooking.entity.Passenger;
import com.flightbooking.entity.Payment;
import com.flightbooking.enums.Status;

@Repository
public class BookingDao {

	@Autowired
	private BookingRepository bookingRepository;

	public Booking createBooking(Booking booking) {
		return bookingRepository.save(booking);
	}

	public List<Booking> getAllBookings() {
		return bookingRepository.findAll();
	}

	public Optional<Booking> getBookingById(Integer id) {
		return bookingRepository.findById(id);
	}

	public List<Booking> getBookingByFlightId(Integer id) {
		return bookingRepository.getBookingByFlightId(id);
	}

	public List<Booking> getBookingByDate(LocalDate date) {
		return bookingRepository.getBookingByDate(date);
	}

	public List<Booking> getBookingByStatus(Status status) {
		return bookingRepository.findByStatus(status);
	}

	public List<Passenger> getPassengerByBookingId(Integer id) {
		return bookingRepository.getPassengerByBookingId(id);
	}

	public List<Payment> getPaymentByBookingId(Integer id) {
		return bookingRepository.getPaymentByBookinId(id);
	}

	public void deleteBooking(Booking booking) {
		bookingRepository.delete(booking);
		return;
	}
} 
