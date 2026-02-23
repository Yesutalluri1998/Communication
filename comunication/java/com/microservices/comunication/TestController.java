package com.microservices.comunication;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("test")
public class TestController {
	
	
	@GetMapping("/tagline")
	public String tagline() {
		return "Your Java Stop!";
	}

}
