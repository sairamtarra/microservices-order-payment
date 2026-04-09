package com.example.orderservice.exception;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
	@ExceptionHandler(OrderNotFoundException.class)
	@ResponseStatus(HttpStatus.NOT_FOUND)
	public Map<String, Object> handleOrderNotFound(OrderNotFoundException ex) {
		Map<String, Object> error = new HashMap<>();
		error.put("message", ex.getMessage());
		error.put("status", HttpStatus.NOT_FOUND.value());
		return error;
	}

	@ExceptionHandler(Exception.class)
	public Map<String, Object> handleGeneralException(Exception ex) {
		Map<String, Object> error = new HashMap<>();
		error.put("message", "Something went wrong");
		error.put("status", 500);
		return error;

	}
}
