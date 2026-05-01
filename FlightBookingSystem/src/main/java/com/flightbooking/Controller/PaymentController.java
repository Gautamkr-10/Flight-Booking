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
import com.flightbooking.Services.PaymentServices;
import com.flightbooking.dto.ResponseStructure;
import com.flightbooking.entity.Payment;
import com.flightbooking.enums.Mode;
import com.flightbooking.enums.Status;

@RestController
@RequestMapping("/payment")
public class PaymentController {

	@Autowired
	PaymentServices paymentServices;

	@PostMapping
	public ResponseEntity<ResponseStructure<Payment>> recordPayments(@RequestBody Payment payment) {
		return paymentServices.recordPayments(payment);
	}

	@GetMapping("/allpayments")
	public ResponseEntity<ResponseStructure<List<Payment>>> getAllPayment() {
		return paymentServices.getAllPayment();
	}

	@GetMapping("/paymentid/{id}")
	public ResponseEntity<ResponseStructure<Payment>> getPaymentById(@PathVariable Integer id) {
		return paymentServices.getPaymentById(id);
	}

	@GetMapping("/paymetstatus/{status}")
	public ResponseEntity<ResponseStructure<List<Payment>>> getPaymentByStatus(@PathVariable Status status) {
		return paymentServices.getPaymentByStatus(status);
	}

	@GetMapping("/amount/{amount}")
	public ResponseEntity<ResponseStructure<List<Payment>>> getPaymentAmountGreaterThan(@PathVariable Double amount) {
		return paymentServices.getPaymentAmountGreaterThan(amount);
	}

	@GetMapping("/mode/{mode}")
	public ResponseEntity<ResponseStructure<List<Payment>>> getPaymentByModeOfTransaction(@PathVariable Mode mode) {
		return paymentServices.getPaymentByModeOfTransaction(mode);
	}

	@PutMapping("/update/{id}/{status}")
	public ResponseEntity<ResponseStructure<Payment>> updatePaymentStatus(@PathVariable Integer id,
			@PathVariable Status status) {
		return paymentServices.updatePaymentStatus(id, status);
	}

	@GetMapping("/paymentpagination/{pageNo}/{pageSize}/{field}")
	public ResponseEntity<ResponseStructure<Page<Payment>>> getPaymentByPaginationAndSorting(@PathVariable int pageNo,
			@PathVariable int pageSize, @PathVariable String field) {
		return paymentServices.getPaymentByPaginationAndSorting(pageNo, pageSize, field);
	}
}