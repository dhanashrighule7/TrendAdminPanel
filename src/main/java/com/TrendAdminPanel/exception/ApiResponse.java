package com.TrendAdminPanel.exception;


public class ApiResponse<T> {
	private boolean status;
	private int statusCode;
	private String message;
	private T data;
	private long timestamp;

	public boolean isStatus() {
		return status;
	}

	public void setStatus(boolean status) {
		this.status = status;
	}

	public int getStatusCode() {
		return statusCode;
	}

	public void setStatusCode(int statusCode) {
		this.statusCode = statusCode;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public T getData() {
		return data;
	}

	public void setData(T data) {
		this.data = data;
	}

	public long getTimestamp() {
		return timestamp;
	}

	public void setTimestamp(long timestamp) {
		this.timestamp = timestamp;
	}

	public ApiResponse(boolean status, int statusCode, String message, T data, long timestamp) {
		this.status = status;
		this.statusCode = statusCode;
		this.message = message;
		this.data = data;
		this.timestamp = timestamp;
	}

	public ApiResponse(boolean status, String message, T data) {
		this.status = status;
		this.message = message;
		this.data = data;
	}

}
