package com.aditya.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class WelcomeController {

	@GetMapping("/welcome")
	public String getWelcomeMessage() {
		String message="Welcome To The First Microservices ";
		return message; 
	}
}
