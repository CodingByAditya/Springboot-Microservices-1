package com.aditya.Communication;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(name="LOADBALANCING")
public interface FiegnClientService1 {

	@GetMapping("/load")
	public String getMessage();
}
