package com.example.paymentservice.exception;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
	@ExceptionHandler(PaymentNotFoundException.class)
	@ResponseStatus(HttpStatus.NOT_FOUND)
	public Map<String, Object> handlePaymentNotFoundException(PaymentNotFoundException ex) {
		Map<String, Object> error = new HashMap<>();
		error.put("message", ex.getMessage());
		error.put("status", 404);
		return error;
	}

	@ExceptionHandler(Exception.class)
	@ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
	public Map<String, Object> handleException(Exception ex) {
		Map<String, Object> error = new HashMap<>();
		error.put("message", "something went wrong");
		error.put("status", 500);
		return error;
	}
}
