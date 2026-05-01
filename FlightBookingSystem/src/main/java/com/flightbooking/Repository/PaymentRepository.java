package com.flightbooking.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.flightbooking.entity.Payment;
import com.flightbooking.enums.Mode;
import com.flightbooking.enums.Status;

public interface PaymentRepository extends JpaRepository<Payment, Integer> {

	public List<Payment> findByStatus(Status status);
	
	public List<Payment> findByAmountGreaterThan(Double amount);
	
	public List<Payment> findByMode(Mode mode);
}
