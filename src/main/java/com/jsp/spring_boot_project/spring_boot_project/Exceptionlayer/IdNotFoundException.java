package com.jsp.spring_boot_project.spring_boot_project.Exceptionlayer;

public class IdNotFoundException extends RuntimeException {
	public IdNotFoundException(String message) {
		super(message);
	}

}
