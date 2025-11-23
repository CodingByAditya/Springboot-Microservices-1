package com.aditya.exceptionhandler;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(value = MethodArgumentNotValidException.class)
	public ResponseEntity<Object> methodArgumentException(MethodArgumentNotValidException exception){
		Map<String,String> errorMap=new HashMap<String,String>();
		exception.getFieldErrors().stream().forEach(error->errorMap.put(error.getField(), error.getDefaultMessage()));
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorMap);
		
	}
	@ExceptionHandler(value = DataNotFoundException.class)
	public ResponseEntity<Object> dataNotFoundException(DataNotFoundException exception){
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(exception.getMessage());
}
}