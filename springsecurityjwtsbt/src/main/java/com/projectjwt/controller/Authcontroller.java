package com.projectjwt.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.projectjwt.dto.LoginDTO;
import com.projectjwt.dto.RegisterDTO;
import com.projectjwt.entity.Users;
import com.projectjwt.service.Authservice;
import com.projectjwt.service.Jwtservice;
//import com.security.dto.LoginDTO;
//import com.security.dto.RegisterDTO;
//import com.security.entity.Users;
//import com.security.service.AuthService;
//import com.security.service.JwtService;

@RestController
public class Authcontroller {
	
	@Autowired
	private Authservice authService;
	@Autowired
	private Jwtservice jwtService;
	
	@GetMapping("/register")
	public String register() {
		return "Register endpoint";
	}
	@GetMapping("/bindu")
	public String registerbindy() {
		return "Register endpoint bindu";
	}
	@PostMapping("/register")
	public Users register(@RequestBody RegisterDTO register) {
		return authService.register(register);
	}
	@PostMapping("/login")
	public String login(@RequestBody LoginDTO loginDto) {
		Users user = authService.login(loginDto);
		System.out.println(user.getName()+"------------myyyy-------");
		if (user == null) {
			return "Invalid credentials";
		} else {
			return jwtService.generateToken(user);
		}
	}
}
