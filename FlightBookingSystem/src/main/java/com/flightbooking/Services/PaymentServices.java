package com.flightbooking.Services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import com.flightbooking.Dao.PaymentDao;
import com.flightbooking.dto.ResponseStructure;
import com.flightbooking.entity.Payment;
import com.flightbooking.enums.Mode;
import com.flightbooking.enums.Status;
import com.flightbooking.exception.PassengerNotFoundException;
import com.flightbooking.exception.PaymentIdNotFoundException;
import com.flightbooking.exception.PaymentRecordNotFoundException;

@Service
public class PaymentServices {

	@Autowired
	private PaymentDao paymentDao;

	public ResponseEntity<ResponseStructure<Payment>> recordPayments(Payment payment) {

		ResponseStructure<Payment> response = new ResponseStructure<Payment>();
		response.setStatusCode(HttpStatus.CREATED.value());
		response.setMessage("Payment Success");
		response.setData(paymentDao.recordPayment(payment));
		return new ResponseEntity<ResponseStructure<Payment>>(response, HttpStatus.CREATED);
	}

	public ResponseEntity<ResponseStructure<List<Payment>>> getAllPayment() {

		if (!paymentDao.getAllPayment().isEmpty()) {
			ResponseStructure<List<Payment>> response = new ResponseStructure<List<Payment>>();
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Payment record retrieved");
			response.setData(paymentDao.getAllPayment());
			return new ResponseEntity<ResponseStructure<List<Payment>>>(response, HttpStatus.CREATED);
		} else {
			throw new PaymentRecordNotFoundException("No payment record found");
		}
	}

	public ResponseEntity<ResponseStructure<Payment>> getPaymentById(Integer id) {
		ResponseStructure<Payment> response = new ResponseStructure<Payment>();
		Optional<Payment> opt = paymentDao.getPaymentById(id);
		if (!opt.isEmpty()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Payment record retrieved");
			response.setData(opt.get());
			return new ResponseEntity<ResponseStructure<Payment>>(response, HttpStatus.OK);
		} else {
			throw new PaymentIdNotFoundException("Payment id not found Since it is wrong");
		}
	}

	public ResponseEntity<ResponseStructure<List<Payment>>> getPaymentByStatus(Status status) {
		ResponseStructure<List<Payment>> response = new ResponseStructure<List<Payment>>();
		List<Payment> payment = paymentDao.getPaymentByStatus(status);
		if (!payment.isEmpty()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Payment record retrieved using status");
			response.setData(paymentDao.getPaymentByStatus(status));
			return new ResponseEntity<ResponseStructure<List<Payment>>>(response, HttpStatus.CREATED);
		}

		else {
			throw new PaymentRecordNotFoundException("No payment record found by status");
		}
	}

	public ResponseEntity<ResponseStructure<List<Payment>>> getPaymentAmountGreaterThan(Double amount) {
		ResponseStructure<List<Payment>> response = new ResponseStructure<List<Payment>>();
		List<Payment> payment = paymentDao.getPymentAmountGreaterThan(amount);
		if (!payment.isEmpty()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Payment record retrieved using status");
			response.setData(payment);
			return new ResponseEntity<ResponseStructure<List<Payment>>>(response, HttpStatus.CREATED);
		}

		else {
			throw new PaymentRecordNotFoundException("No payment record found by amount");
		}
	}

	public ResponseEntity<ResponseStructure<List<Payment>>> getPaymentByModeOfTransaction(Mode mode) {
		ResponseStructure<List<Payment>> response = new ResponseStructure<List<Payment>>();
		List<Payment> payment = paymentDao.getPymentByModeOfTransaction(mode);
		if (!payment.isEmpty()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Payment record retrieved using Mode Of Transaction");
			response.setData(payment);
			return new ResponseEntity<ResponseStructure<List<Payment>>>(response, HttpStatus.CREATED);
		}

		else {
			throw new PaymentRecordNotFoundException(mode + " mode does not found");
		}
	}

	public ResponseEntity<ResponseStructure<Payment>> updatePaymentStatus(Integer id, Status status) {
	    ResponseStructure<Payment> response = new ResponseStructure<>();
	    Optional<Payment> opt = paymentDao.getPaymentById(id);

	    if (opt.isPresent()) {
	        Payment payment = opt.get();
	        payment.setStatus(status); // update the payment status
	        paymentDao.recordPayment(payment); // save updated payment back to DB

	        response.setStatusCode(HttpStatus.OK.value());
	        response.setMessage("Payment status updated successfully to " + status);
	        response.setData(payment);

	        return new ResponseEntity<>(response, HttpStatus.OK);
	    } else {
	        throw new PaymentIdNotFoundException("Payment not found with id " + id);
	    }
	}


	

	public ResponseEntity<ResponseStructure<Page<Payment>>> getPaymentByPaginationAndSorting(int pageNo, int pageSize,
			String field) {
		ResponseStructure<Page<Payment>> response = new ResponseStructure<Page<Payment>>();
		Page<Payment> page = paymentDao.getPaymentByPaginationAndSorting(pageNo, pageSize, field);
		if (!page.isEmpty()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Payment found by pagination and sorting");
			response.setData(page);
			return new ResponseEntity<ResponseStructure<Page<Payment>>>(response, HttpStatus.OK);
		} else {
			throw new PassengerNotFoundException("Payment not found by pagination and sorting");
		}
	}

}
