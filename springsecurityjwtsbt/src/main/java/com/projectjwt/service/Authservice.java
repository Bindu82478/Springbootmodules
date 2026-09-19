package com.projectjwt.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.projectjwt.dto.LoginDTO;
import com.projectjwt.dto.RegisterDTO;
import com.projectjwt.entity.Users;
import com.projectjwt.repository.UserRepository;

@Service
public class Authservice {
	@Autowired
	private UserRepository repo;
	@Autowired
	private PasswordEncoder encoder;
	@Autowired
	private AuthenticationManager authenticationManager;

	public Users register(RegisterDTO register) {
		Users user = new Users();
		user.setName(register.getName());
		user.setEmail(register.getEmail());
		user.setPassword(encoder.encode(register.getPassword()));
		user.setRole(register.getRole());
		return repo.save(user);
		//insert into users (name, email, password, role) values (?, ?, ?, ?);
	}
	public Users login(LoginDTO input) {
		Users user = repo.findByEmail(input.getEmail());

		if (user != null && encoder.matches(input.getPassword(), user.getPassword())) {
			authenticationManager
					.authenticate(new UsernamePasswordAuthenticationToken(
							input.getEmail(), input.getPassword()));
			return user;
		}
		return null;
	}
}
