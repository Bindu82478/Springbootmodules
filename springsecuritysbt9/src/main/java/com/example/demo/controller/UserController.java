package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {

	@GetMapping("/user")
	public String user() {
		return "hellowuser";
	}
	@GetMapping("/register")
	public String register() {
		return "hello please regsiter";
	}
	@GetMapping("/homer")
	public String home() {
		System.out.println("i am good");
		return "hello home";
	}
}
