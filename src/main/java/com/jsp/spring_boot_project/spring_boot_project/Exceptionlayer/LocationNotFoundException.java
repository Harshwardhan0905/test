package com.jsp.spring_boot_project.spring_boot_project.Exceptionlayer;

public class LocationNotFoundException extends RuntimeException {
	public LocationNotFoundException(String message) {
		super(message);
	}

}
