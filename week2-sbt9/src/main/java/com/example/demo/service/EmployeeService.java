package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Employee;
import com.example.demo.entity.Profile;
import com.example.demo.repository.EmployeeRepository;

@Service
public class EmployeeService {
	@Autowired
	private EmployeeRepository er;
	
	public EmployeeService(EmployeeRepository employeeRepository) {
		this.er = employeeRepository;
	}
	public List<Employee> getAllEmployees() {
		return er.findAll();
		}
	public String addEmployee(Employee employee) {
		if (employee.getProfile() != null) {
			Profile profile = employee.getProfile();
			profile.setEmployee(employee);
		}
		
		// Add Project
		if (employee.getProjects() != null) {
			employee.getProjects().forEach(
					project -> project.setEmployee(employee));
		}
		
		er.save(employee);
		// insert into employees
		// insert into profiles
		// insert into projects
		//CascadeType.ALL will save the profile as well
		return "Employee added successfully";
	}
}
