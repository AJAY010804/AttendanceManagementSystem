package com.example.ams.exception;

public class AttendanceNotFoundException extends RuntimeException{
	
	public static final long serialVersionUID =1L;

	public AttendanceNotFoundException(String message) {
		super(message);
	}
	
	
}
