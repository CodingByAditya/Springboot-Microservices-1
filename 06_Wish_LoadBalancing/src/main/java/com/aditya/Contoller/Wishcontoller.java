package com.aditya.Contoller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.aditya.Communication.FiegnClientService1;


@RestController
public class Wishcontoller {

	 @Autowired
		private FiegnClientService1 service;
		
		@GetMapping("/wish")
		public String getWishMessage() {
			String welcomeServiceMsg=service.getMessage();
			String wishmessage="Hiii........";
			return wishmessage+"     "+welcomeServiceMsg; 
		}
}
