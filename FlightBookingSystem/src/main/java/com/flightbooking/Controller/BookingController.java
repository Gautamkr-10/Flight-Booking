package com.flightbooking.Controller;

import java.time.LocalDate;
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
import com.flightbooking.Services.BookingServices;
import com.flightbooking.dto.ResponseStructure;
import com.flightbooking.entity.Booking;
import com.flightbooking.entity.Passenger;
import com.flightbooking.entity.Payment;
import com.flightbooking.enums.Status;

@RestController
@RequestMapping("/booking")
public class BookingController {

	@Autowired
	private BookingServices bookingService;

	@PostMapping
	public ResponseEntity<ResponseStructure<Booking>> createBooking(@RequestBody Booking booking) {
		return bookingService.createBooking(booking);
	}

	@GetMapping("/allbooking")
	public ResponseEntity<ResponseStructure<List<Booking>>> getAllBookings() {
		return bookingService.getAllBookings();
	}

	@GetMapping("/{id}")
	public ResponseEntity<ResponseStructure<Booking>> getBookingById(@PathVariable Integer id) {
		return bookingService.getBookingById(id);
	}

	@GetMapping("/flightid/{id}")
	public ResponseEntity<ResponseStructure<List<Booking>>> getBookingByFlightId(@PathVariable Integer id) {
		return bookingService.getBookingByFlightId(id);
	}

	@GetMapping("/date/{date}")
	public ResponseEntity<ResponseStructure<List<Booking>>> getBookingByDate(@PathVariable LocalDate date) {
		return bookingService.getBookingByDate(date);
	}

	@GetMapping("/status/{status}")
	public ResponseEntity<ResponseStructure<List<Booking>>> getBookingByStatus(@PathVariable Status status) {
		return bookingService.getBookingByStatus(status);
	}

	@GetMapping("/passenger/{id}")
	public ResponseEntity<ResponseStructure<List<Passenger>>> getPassengerByBookingId(@PathVariable Integer id) {
		return bookingService.getPassengerByBookingId(id);
	}

	@GetMapping("/payment/{id}")
	public ResponseEntity<ResponseStructure<List<Payment>>> getPaymentByBookingId(@PathVariable Integer id) {
		return bookingService.getPaymentByBookingId(id);
	}

	@PutMapping("id/{id}/status/{status}")
	public ResponseEntity<ResponseStructure<Booking>> updateBookingStatus(@PathVariable Integer id,
			@PathVariable Status status) {
		return bookingService.updateBookingStatus(id, status);
	}

	@DeleteMapping("/delete/{id}")
	public ResponseEntity<ResponseStructure<String>> deleteBooking(@PathVariable Integer id) {
		return bookingService.deleteBooking(id); 
	}
}
