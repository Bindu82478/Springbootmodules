package com.securityoauth.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController 
public class AuthController {
	@GetMapping("/hello")
	public String hello() {
		return "Hello from Spring Boot App!";
	}
	
	@GetMapping("/home")
	public String home() {
		return "Welcome to the home page!";
	}
}
