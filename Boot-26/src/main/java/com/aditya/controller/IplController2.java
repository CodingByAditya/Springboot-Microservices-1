package com.aditya.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class IplController2 {

	@GetMapping("/csk")
	public String Wish() {
		return "Chennai super king";
	}
	@GetMapping("/mi")
	public String message() {
		return "Mumbai indians";
	}
	@GetMapping("/rcb")
	public String team() {
		return "Royal challanger bengaluru";
	}
}
