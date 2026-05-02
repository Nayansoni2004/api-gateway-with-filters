package com.isrdc;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class M10ApiGatewayApplication {

	public static void main(String[] args) {
		SpringApplication.run(M10ApiGatewayApplication.class, args);
	}

}
