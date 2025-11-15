package com.jsp.spring_boot_project.spring_boot_project.Exceptionlayer;

public class ContactNotFoundException extends RuntimeException {
	public ContactNotFoundException(String message) {
		super(message);
	}

}
