package com.aditya.contoller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.aditya.service.WeatherService;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;

@RestController
public class WeatherContoller {

	@Autowired
	private WeatherService weatherService;
	
	@GetMapping("/weather")
	@CircuitBreaker(name="getWeatherCircuitBreaker",fallbackMethod = "fallbackGetWeather")
	public String getweather(@RequestParam String city) {		
		return weatherService.getWeather(city);
	}
	public String fallbackGetWeather(String city,Throwable throwable) {
		System.out.println("weather service connecting.......");
		return String.format("Weather Service is currently down. Please try again later...",city);
	}
}
