package com.aditya.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class IplController {

	@GetMapping("/csk")
	@ResponseBody
	public String Wish() {
		return "Csk";
	}
	@GetMapping("/mi")
	@ResponseBody
	public String message() {
		return "MI";
	}
	@GetMapping("/rcb")
	@ResponseBody
	public String team() {
		return "RCB";
	}
}
