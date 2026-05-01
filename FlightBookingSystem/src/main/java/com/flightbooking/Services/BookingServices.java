package com.flightbooking.Services;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import com.flightbooking.Dao.BookingDao;
import com.flightbooking.Repository.FlightRepository;
import com.flightbooking.dto.ResponseStructure;
import com.flightbooking.entity.Booking;
import com.flightbooking.entity.Flight;
import com.flightbooking.entity.Passenger;
import com.flightbooking.entity.Payment;
import com.flightbooking.enums.Status;
import com.flightbooking.exception.BookingNotFoundException;
import com.flightbooking.exception.FlightNotFoundException;
import com.flightbooking.exception.IdNotFoundException;

@Service
public class BookingServices {

	@Autowired
	private BookingDao bookingDao;
	@Autowired
	FlightRepository flightRepository;

	public ResponseEntity<ResponseStructure<Booking>> createBooking(Booking booking) {

		Optional<Flight> opt = flightRepository.findById(booking.getFlight().getId());
		if (opt.isPresent()) {
			booking.setFlight(opt.get());
			ResponseStructure<Booking> response = new ResponseStructure<Booking>();
			int avilableSeat=booking.getFlight().getTotalSeat();
			List<Passenger> passenger=booking.getPassanger();
			int totalPassenger=passenger.size();
			avilableSeat-=totalPassenger;
			booking.getFlight().setTotalSeat(avilableSeat);
			double bookingPrice=booking.getFlight().getPrice();
			double totalAmount=totalPassenger*bookingPrice;
			Payment pay=booking.getPayment();
			
			if(pay != null) 
			{
				booking.getPayment().setAmount(totalAmount); 
			}
			
			else {
				throw new BookingNotFoundException("Booking is not there for payment");
			}
			booking.getPayment().setBooking(booking);
			for (Passenger p : booking.getPassanger()) {
				p.setBooking(booking);
			}
			
			response.setStatusCode(HttpStatus.CREATED.value());
			response.setMessage("Booking Success");
			response.setData(bookingDao.createBooking(booking));

			return new ResponseEntity<ResponseStructure<Booking>>(response, HttpStatus.CREATED);
		}
		else {
			throw new FlightNotFoundException("Flight not found since flight id does not exist");
		}
	}

	public ResponseEntity<ResponseStructure<List<Booking>>> getAllBookings() {
		ResponseStructure<List<Booking>> response = new ResponseStructure<List<Booking>>();
		List<Booking> bookings = bookingDao.getAllBookings();
		if (!bookingDao.getAllBookings().isEmpty()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("All booking retrieved");
			response.setData(bookings);
			return new ResponseEntity<ResponseStructure<List<Booking>>>(response, HttpStatus.OK);
		} else {
			throw new BookingNotFoundException("No Booking Record found");
		}

	}

	public ResponseEntity<ResponseStructure<Booking>> getBookingById(Integer id) {
		ResponseStructure<Booking> response = new ResponseStructure<Booking>();
		Optional<Booking> opt = bookingDao.getBookingById(id);
		if (!opt.isEmpty()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Booking Retrieved BY y ID");
			response.setData(opt.get());
			return new ResponseEntity<ResponseStructure<Booking>>(response, HttpStatus.OK);
		} else {
			throw new IdNotFoundException("ID does not exist3");
		}
	}

	public ResponseEntity<ResponseStructure<List<Booking>>> getBookingByFlightId(Integer id) {
		ResponseStructure<List<Booking>> response = new ResponseStructure<List<Booking>>();
		List<Booking> bookings = bookingDao.getBookingByFlightId(id);
		if (!bookings.isEmpty()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Getting Booking details by flight id");
			response.setData(bookings);
			return new ResponseEntity<ResponseStructure<List<Booking>>>(response, HttpStatus.OK);
		} else {
			throw new BookingNotFoundException("Booking details is not there");
		}
	}

	public ResponseEntity<ResponseStructure<List<Booking>>> getBookingByDate(LocalDate date) {
		ResponseStructure<List<Booking>> response = new ResponseStructure<List<Booking>>();
		List<Booking> bookings = bookingDao.getBookingByDate(date);
		if (!bookings.isEmpty()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Getting Booking details by Booking Date");
			response.setData(bookings);
			return new ResponseEntity<ResponseStructure<List<Booking>>>(response, HttpStatus.OK);
		} else {
			throw new BookingNotFoundException("Booking " + date + " date details not present !");

		}
	}

	public ResponseEntity<ResponseStructure<List<Booking>>> getBookingByStatus(Status status) {
		ResponseStructure<List<Booking>> response = new ResponseStructure<List<Booking>>();
		List<Booking> bookings = bookingDao.getBookingByStatus(status);
		if (!bookings.isEmpty()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Getting Booking details by Booking Status");
			response.setData(bookings);
			return new ResponseEntity<ResponseStructure<List<Booking>>>(response, HttpStatus.OK);
		} else {
			throw new BookingNotFoundException("Booking " + status + " status details not present !");

		}
	}

	public ResponseEntity<ResponseStructure<List<Passenger>>> getPassengerByBookingId(Integer id) {
		ResponseStructure<List<Passenger>> response = new ResponseStructure<List<Passenger>>();
		List<Passenger> passenger = bookingDao.getPassengerByBookingId(id);
		if (!passenger.isEmpty()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Getting passenger by booking id");
			response.setData(passenger);
			return new ResponseEntity<ResponseStructure<List<Passenger>>>(response, HttpStatus.OK);
		} else {
			throw new BookingNotFoundException("passenger not exist with this id " + id);

		}
	}

	public ResponseEntity<ResponseStructure<List<Payment>>> getPaymentByBookingId(Integer id) {
		ResponseStructure<List<Payment>> response = new ResponseStructure<List<Payment>>();
		List<Payment> payment = bookingDao.getPaymentByBookingId(id);
		if (!payment.isEmpty()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Getting payment by booking id");
			response.setData(payment);
			return new ResponseEntity<ResponseStructure<List<Payment>>>(response, HttpStatus.OK);
		} else {
			throw new BookingNotFoundException("payment not exist with this id " + id);

		}
	}

	public ResponseEntity<ResponseStructure<Booking>> updateBookingStatus(Integer id, Status status) {
	    ResponseStructure<Booking> response = new ResponseStructure<>();
	    Optional<Booking> opt = bookingDao.getBookingById(id);

	    if (opt.isPresent()) {
	        Booking booking = opt.get();
	        booking.setStatus(status); // update the status
	        bookingDao.createBooking(booking); // reuse save method from DAO

	        response.setStatusCode(HttpStatus.OK.value());
	        response.setMessage("Booking status updated successfully to " + status);
	        response.setData(booking);

	        return new ResponseEntity<>(response, HttpStatus.OK);
	    } else {
	        throw new BookingNotFoundException("Booking not found with id " + id);
	    }
	}

	public ResponseEntity<ResponseStructure<String>> deleteBooking(Integer id){
		ResponseStructure<String> response=new ResponseStructure<String>();
		
		Optional<Booking> opt=bookingDao.getBookingById(id);
		if(opt.isPresent()) {
			bookingDao.deleteBooking(opt.get());
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Booking delete Success");
			response.setData("Deleted");
			return new ResponseEntity<ResponseStructure<String>>(response, HttpStatus.OK);
		}
		else 
		{
			throw new IdNotFoundException("Record is not  found for this id");
		}
		
	}

}
