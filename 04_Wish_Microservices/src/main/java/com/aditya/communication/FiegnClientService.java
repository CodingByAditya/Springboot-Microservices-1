package com.aditya.communication;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(name="WELCOME-MICROSERVICES")
public interface FiegnClientService {

	@GetMapping("/welcome")
	public String getMessage();

	
	
}
