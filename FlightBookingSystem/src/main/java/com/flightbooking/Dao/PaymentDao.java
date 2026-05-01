package com.flightbooking.Dao;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;
import com.flightbooking.Repository.PaymentRepository;
import com.flightbooking.entity.Payment;
import com.flightbooking.enums.Mode;
import com.flightbooking.enums.Status;

@Repository
public class PaymentDao {

	@Autowired
	private PaymentRepository paymentRepository;

	public Payment recordPayment(Payment payment) {
		return paymentRepository.save(payment);
	}

	public List<Payment> getAllPayment() {
		return paymentRepository.findAll();
	}

	public Optional<Payment> getPaymentById(Integer id) {
		return paymentRepository.findById(id);
	}

	public List<Payment> getPaymentByStatus(Status status) {
		return paymentRepository.findByStatus(status);
	}

	public List<Payment> getPymentAmountGreaterThan(Double amount) {
		return paymentRepository.findByAmountGreaterThan(amount);
	}

	public List<Payment> getPymentByModeOfTransaction(Mode mode) {
		return paymentRepository.findByMode(mode);
	}

	public Payment updatePaymentStatus(Payment payment) {
		return paymentRepository.save(payment);
	}

	public Page<Payment> getPaymentByPaginationAndSorting(int pageNo, int pageSize, String field) {
		return paymentRepository.findAll(PageRequest.of(pageNo, pageSize, Sort.by(field).ascending()));
	}
}
