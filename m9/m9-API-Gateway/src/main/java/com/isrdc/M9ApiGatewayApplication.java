package com.isrdc;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@EnableDiscoveryClient
@SpringBootApplication
public class M9ApiGatewayApplication {

	public static void main(String[] args) {
		SpringApplication.run(M9ApiGatewayApplication.class, args);
	}

}
