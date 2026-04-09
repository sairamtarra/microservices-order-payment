package com.example.paymentservice.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.paymentservice.dto.PaymentRequest;
import com.example.paymentservice.dto.PaymentResponse;
import com.example.paymentservice.exception.PaymentNotFoundException;
import com.example.paymentservice.model.Payment;
import com.example.paymentservice.repository.PaymentRepository;

@Service
public class PaymentService {

	@Autowired
	PaymentRepository repository;

	public PaymentResponse savePayment(PaymentRequest request) {
		Payment payment = new Payment();
		payment.setOrderId(request.getOrderId());
		payment.setAmount(request.getAmount());
		payment.setStatus(request.getStatus());
		Payment saved = repository.save(payment);

		PaymentResponse response = new PaymentResponse();
		response.setId(saved.getId());
		response.setOrderId(saved.getOrderId());
		response.setAmount(saved.getAmount());
		response.setStatus(saved.getStatus());
		return response;
	}

	public List<PaymentResponse> getAllPayments() {

		List<Payment> payments = repository.findAll();
		if (payments.isEmpty()) {
			throw new PaymentNotFoundException("No payments found");
		}
		return payments.stream().map(payment -> {
			PaymentResponse response = new PaymentResponse();
			response.setId(payment.getId());
			response.setOrderId(payment.getOrderId());
			response.setAmount(payment.getAmount());
			response.setStatus(payment.getStatus());
			return response;
		}).toList();
	}
}
