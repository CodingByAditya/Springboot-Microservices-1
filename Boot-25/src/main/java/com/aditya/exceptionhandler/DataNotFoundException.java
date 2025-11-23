package com.aditya.exceptionhandler;

public class DataNotFoundException extends RuntimeException {

	public DataNotFoundException(String s) {
		super(s);
	}
}
