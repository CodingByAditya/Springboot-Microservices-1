package com.aditya.service;

import org.springframework.stereotype.Service;

import io.github.resilience4j.ratelimiter.annotation.RateLimiter;

@Service
public class WeatherService {

	@RateLimiter(name="getWeatherRateLimitor",fallbackMethod = "fallbackGetWeather")
	public String getWeather(String city) {
		return String.format("Mansoon in the city: %s",city);
	}
	public String fallbackGetWeather(Throwable throwable) {
		return "Too many request. Please try again....";
	}
  }
