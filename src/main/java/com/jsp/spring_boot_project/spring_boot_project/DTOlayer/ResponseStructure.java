package com.jsp.spring_boot_project.spring_boot_project.DTOlayer;

import java.util.List;
import java.util.Optional;

import org.springframework.http.ResponseEntity;

import com.jsp.spring_boot_project.spring_boot_project.Entity.Attendee;
import com.jsp.spring_boot_project.spring_boot_project.Entity.Event;
import com.jsp.spring_boot_project.spring_boot_project.Entity.Organizer;

public class ResponseStructure<T> {
	private int StatusCode;
	private String message;
	private T data;
	public int getStatusCode() {
		return StatusCode;
	}
	public void setStatusCode(int statusCode) {
		this.StatusCode = statusCode;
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
	
	
	
	


}
