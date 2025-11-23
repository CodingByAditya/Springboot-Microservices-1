package com.aditya.Filters;

import java.util.List;
import java.util.Set;

import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.http.HttpHeaders;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;

import reactor.core.publisher.Mono;

@Component
public class MyFilter implements GlobalFilter{

	@Override
	public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
		System.out.println("*****Filter is running for validation*****");
		ServerHttpRequest request = exchange.getRequest();
		HttpHeaders headers = request.getHeaders();
		Set<String> keySet = headers.keySet();
		
		if(!keySet.contains("SecretMsg")) {
			throw new RuntimeException("Sorry!!!!! Invalid Request...");
		}
		List<String> list = headers.get("SecretMsg");
		if(!list.get(0).equals("Adi2005")) {
			throw new RuntimeException("Sorry!!!!! Invalid Request...");
		}			
		return chain.filter(exchange);
	}
}
