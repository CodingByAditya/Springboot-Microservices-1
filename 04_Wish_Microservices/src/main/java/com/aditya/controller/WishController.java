package com.aditya.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.aditya.communication.FiegnClientService;

@RestController
public class WishController {
	
    @Autowired
	private FiegnClientService service;
	
	@GetMapping("/wish")
	public String getWishMessage() {
		String welcomeServiceMsg=service.getMessage();
		String wishmessage="Hiii........";
		return wishmessage+"     "+welcomeServiceMsg; 
	}
}
