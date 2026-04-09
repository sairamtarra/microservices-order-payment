package com.example.orderservice.dto;

import lombok.Data;

@Data
public class OrderResponse {
	private Long id;
	private String productName;
	private int quantity;
	private double price;
}
