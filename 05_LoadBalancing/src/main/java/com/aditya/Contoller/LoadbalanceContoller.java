package com.aditya.Contoller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class LoadbalanceContoller {

	@Autowired
	private Environment environment;
	
	@GetMapping("/load")
	public String getLoadMessage() {
		String runningPort=environment.getProperty("server.port");
		String message="The First LoadBalancing Microservices Running On The Port = "+runningPort;
		return message; 
	}
}
