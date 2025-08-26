package com.TrendAdminPanel.exception;

import java.util.Collections;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(AppException.class)
	public ResponseEntity<ApiResponse<List<Object>>> handleAppException(AppException ex) {
		ApiResponse<List<Object>> response = new ApiResponse<>(false, ex.getHttpStatus().value(), ex.getMessage(),
				Collections.emptyList(), System.currentTimeMillis());
		return new ResponseEntity<>(response, ex.getHttpStatus());
	}

	@ExceptionHandler(Exception.class)
	public ResponseEntity<ApiResponse<List<Object>>> handleGlobalException(Exception ex) {
		ApiResponse<List<Object>> response = new ApiResponse<>(false, HttpStatus.INTERNAL_SERVER_ERROR.value(),
				"Something went wrong", Collections.emptyList(), System.currentTimeMillis());
		return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
	}
}
