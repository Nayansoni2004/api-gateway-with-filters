package com.isrdc.feigns;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(name="m9b")
public interface M9bFeignClient {
	@GetMapping("/info")
	public String requestToM9bInfo();
}
