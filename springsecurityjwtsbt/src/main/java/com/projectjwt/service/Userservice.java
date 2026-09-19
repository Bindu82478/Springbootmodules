package com.projectjwt.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.projectjwt.entity.Users;
import com.projectjwt.repository.UserRepository;
@Service

public class Userservice {
	@Autowired
	public UserRepository repo;
	
	public List<Users> getAllUsers() {
		return repo.findAll();
	}
	
	public Users getUserById(Long id) {
		return repo.findById(id).orElse(null);
	}
}
