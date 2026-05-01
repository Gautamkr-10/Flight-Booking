package com.flightbooking.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;
import com.flightbooking.dto.ResponseStructure;

@ControllerAdvice
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {

	@ExceptionHandler(FlightNotFoundException.class)
	public ResponseEntity<ResponseStructure<String>> handleFlightNotFoundException(FlightNotFoundException exception) {
		ResponseStructure<String> response = new ResponseStructure<String>();
		response.setStatusCode(HttpStatus.NOT_FOUND.value());
		response.setData(exception.getMessage());
		response.setMessage("Falilure");

		return new ResponseEntity<ResponseStructure<String>>(response, HttpStatus.NOT_FOUND);

	}

	@ExceptionHandler(IdNotFoundException.class)
	public ResponseEntity<ResponseStructure<String>> handleINFE(IdNotFoundException exception) {
		ResponseStructure<String> response = new ResponseStructure<String>();
		response.setStatusCode(HttpStatus.NOT_FOUND.value());
		response.setData(exception.getMessage());
		response.setMessage("Falilure");

		return new ResponseEntity<ResponseStructure<String>>(response, HttpStatus.NOT_FOUND);

	}

	@ExceptionHandler(PassengerNotFoundException.class)
	public ResponseEntity<ResponseStructure<String>> handlePNFE(PassengerNotFoundException e) {
		ResponseStructure<String> response = new ResponseStructure<String>();
		response.setStatusCode(HttpStatus.NOT_FOUND.value());
		response.setData(e.getMessage());
		response.setMessage("Fail");

		return new ResponseEntity<ResponseStructure<String>>(response, HttpStatus.NOT_FOUND);

	}

	@ExceptionHandler(PassengerIdNotFoundException.class)
	public ResponseEntity<ResponseStructure<String>> handlePINFE(PassengerIdNotFoundException e) {
		ResponseStructure<String> response = new ResponseStructure<String>();
		response.setStatusCode(HttpStatus.NOT_FOUND.value());
		response.setData(e.getMessage());
		response.setMessage("Passenger not exis");

		return new ResponseEntity<ResponseStructure<String>>(response, HttpStatus.NOT_FOUND);

	}

	@ExceptionHandler(PaymentRecordNotFoundException.class)
	public ResponseEntity<ResponseStructure<String>> handlePRNFE(PaymentRecordNotFoundException e) {
		ResponseStructure<String> response = new ResponseStructure<String>();
		response.setStatusCode(HttpStatus.NOT_FOUND.value());
		response.setData(e.getMessage());
		response.setMessage("No Payments");

		return new ResponseEntity<ResponseStructure<String>>(response, HttpStatus.NOT_FOUND);

	}

	@ExceptionHandler(PaymentIdNotFoundException.class)
	public ResponseEntity<ResponseStructure<String>> handlePRNFE(PaymentIdNotFoundException e) {
		ResponseStructure<String> response = new ResponseStructure<String>();
		response.setStatusCode(HttpStatus.NOT_FOUND.value());
		response.setData(e.getMessage());
		response.setMessage("Payment Failure");

		return new ResponseEntity<ResponseStructure<String>>(response, HttpStatus.NOT_FOUND);

	}

	@ExceptionHandler(BookingNotFoundException.class)
	public ResponseEntity<ResponseStructure<String>> handleBNFE(BookingNotFoundException e) {
		ResponseStructure<String> response = new ResponseStructure<String>();
		response.setStatusCode(HttpStatus.NOT_FOUND.value());
		response.setData(e.getMessage());
		response.setMessage("Booking does exist");

		return new ResponseEntity<ResponseStructure<String>>(response, HttpStatus.NOT_FOUND);

	}

}
