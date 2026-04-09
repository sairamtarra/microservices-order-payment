package com.example.orderservice.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.example.orderservice.dto.PaymentRequest;

@FeignClient(name = "paymentservice", url = "http://localhost:8088")
public interface PaymentClient {

	@PostMapping("/payments")
	String createPayment(@RequestBody PaymentRequest request);
}
