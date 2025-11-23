package com.aditya.contoller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/message")
public class ConfigContoller {
	
    @Value("${service.name}")
	private String serviceInfo;
    
    @GetMapping
    public String getServiceInfo() {
    	System.out.println("Service name fetched....."+ serviceInfo);
    	return "service name is:"+serviceInfo;
    }
}
