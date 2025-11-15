package com.jsp.spring_boot_project.spring_boot_project.Exceptionlayer;

public class AttendeeNotFoundException extends RuntimeException {
	public AttendeeNotFoundException(String message) {
		super(message);
	}

}
