package com.aditya.service;

import org.springframework.stereotype.Service;

@Service
public class WeatherService {

    public String getWeather(String city) {
    	     if("error".equalsIgnoreCase(city)) {
    	    	     throw new RuntimeException("Api Failed......");
    	     }else if("timeout".equalsIgnoreCase(city)) {
    	    	      try {
    	    	    	  Thread.sleep(3000);
    	    	      }catch(InterruptedException ie) {
    	    	    	   Thread.currentThread().interrupt();
    	    	      }
    	    	      throw new RuntimeException("System Timeout....");
    	     }
    	     return String.format("Rain In --> "+city);
    }
}
