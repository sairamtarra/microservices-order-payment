package com.example.orderservice.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.orderservice.client.PaymentClient;
import com.example.orderservice.dto.OrderRequest;
import com.example.orderservice.dto.OrderResponse;
import com.example.orderservice.dto.PaymentRequest;
import com.example.orderservice.exception.OrderNotFoundException;
import com.example.orderservice.model.Order;
import com.example.orderservice.repository.OrderRepository;

@Service
public class OrderService {
	@Autowired
	private OrderRepository repository;

	@Autowired
	PaymentClient paymentClient;

	public OrderResponse saveOrder(OrderRequest request) {
		Order order = new Order();
		order.setProductName(request.getProductName());
		order.setQuantity(request.getQuantity());
		order.setPrice(request.getPrice());
		Order saved = repository.save(order);

		PaymentRequest paymentRequest = new PaymentRequest();
		paymentRequest.setOrderId(saved.getId());
		paymentRequest.setAmount(saved.getPrice());
		paymentRequest.setStatus("SUCCESS");

		paymentClient.createPayment(paymentRequest);

		OrderResponse response = new OrderResponse();
		response.setId(saved.getId());
		response.setProductName(saved.getProductName());
		response.setQuantity(saved.getQuantity());
		response.setPrice(saved.getPrice());
		return response;

	}

	public List<OrderResponse> getAllOrders() {

		List<Order> orders = repository.findAll();
		if (orders.isEmpty()) {
			throw new OrderNotFoundException("No orders found");
		}
		return orders.stream().map(order -> {
			OrderResponse response = new OrderResponse();
			response.setId(order.getId());
			response.setProductName(order.getProductName());
			response.setQuantity(order.getQuantity());
			response.setPrice(order.getPrice());
			return response;
		}).toList();
	}
}
