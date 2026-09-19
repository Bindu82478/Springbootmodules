package com.projectjwt.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.projectjwt.entity.Users;
import com.projectjwt.service.Userservice;

@RestController
public class UserController {
	@Autowired
	private Userservice service;	
	
	@GetMapping("/home")
	public String home() {
		return "Hello, World!";
	}
	
	@GetMapping("/users")
	@PreAuthorize("hasRole('ADMIN')")
	public List<Users> getAllUsers() {
		return service.getAllUsers();
	}
}
