package com.example.orderservice.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.orderservice.dto.OrderRequest;
import com.example.orderservice.dto.OrderResponse;
import com.example.orderservice.service.OrderService;

@RestController
public class OrderController {
	@Autowired
	private OrderService service;

	@PostMapping("/orders")
	public OrderResponse createOrder(@RequestBody OrderRequest request) {
		return service.saveOrder(request);
	}

	@GetMapping("/orders")
	public List<OrderResponse> getOrders() {
		return service.getAllOrders();
	}
}
