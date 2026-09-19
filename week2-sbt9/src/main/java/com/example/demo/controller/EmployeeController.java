package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Employee;
import com.example.demo.service.EmployeeService;
@RestController
public class EmployeeController {
	@Autowired
	private final EmployeeService service;
	public EmployeeController(EmployeeService employeeService) {
		this.service = employeeService;
	}
	
	@GetMapping("/employees")
	public List<Employee> getAllEmployees() {
		return service.getAllEmployees();
	}
	
	@PostMapping("/employees")
	public String addEmployee(@RequestBody Employee employee) {
		return service.addEmployee(employee);
	}
}
