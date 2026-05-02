package com.isrdc.rests;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class M9bRestController {
	@GetMapping("/info")
	public String information() {
		return "Hello From M9bRestController: information()";
	}
	
	@GetMapping("/tnc")
	public String transact() {
		return "Hello From M9bRestController: transact()";
	}
}
