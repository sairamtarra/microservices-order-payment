package com.example.paymentservice.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.paymentservice.dto.PaymentRequest;
import com.example.paymentservice.dto.PaymentResponse;
import com.example.paymentservice.service.PaymentService;

@RestController
public class PaymentController {

	@Autowired
	PaymentService service;

	@PostMapping("/payments")
	public PaymentResponse savePayment(@RequestBody PaymentRequest request) {
		return service.savePayment(request);
	}

	@GetMapping("/payments")
	public List<PaymentResponse> getPayments() {
		return service.getAllPayments();
	}
}
