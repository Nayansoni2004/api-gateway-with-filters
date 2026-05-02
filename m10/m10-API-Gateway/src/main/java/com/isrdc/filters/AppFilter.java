package com.isrdc.filters;

import java.util.List;

import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.http.HttpHeaders;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;

import reactor.core.publisher.Mono;

@Component
public class AppFilter implements GlobalFilter {
	@Override
	public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
		// TODO Auto-generated method stub
		
		ServerHttpRequest req = exchange.getRequest();
		
		HttpHeaders hdrs = req.getHeaders();
		
		if(!hdrs.containsHeader("secret"))
			throw new RuntimeException("Invalid Request...");
		
		List<String> values = hdrs.get("secret");
		
		if(!values.get(0).equals("29c47f2"))
			throw new RuntimeException("Invalid Request...");
		
		return chain.filter(exchange);
	}
}
