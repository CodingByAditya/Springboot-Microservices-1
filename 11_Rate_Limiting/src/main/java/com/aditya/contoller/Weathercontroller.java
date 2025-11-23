package com.aditya.contoller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.aditya.service.WeatherService;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.ratelimiter.annotation.RateLimiter;

@RestController
public class Weathercontroller {

	@Autowired
	private WeatherService weatherService;
	
	@GetMapping("/weather")
	public String getweather(@RequestParam String city) {		
		return weatherService.getWeather(city);
}

}