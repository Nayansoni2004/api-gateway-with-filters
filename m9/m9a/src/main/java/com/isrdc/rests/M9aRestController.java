package com.isrdc.rests;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.isrdc.feigns.M9bFeignClient;

@RestController
public class M9aRestController {
	@Autowired
	private M9bFeignClient feignClients;
	
	@GetMapping("/pro")
	public String process() {
		String resp = feignClients.requestToM9bInfo();
		return "Hello From M9aRestController : process() " + resp;
	}
	
}
