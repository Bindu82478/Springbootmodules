package com.example.demo.entity;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
public class Employee {
	@Id
		@GeneratedValue(strategy = GenerationType.IDENTITY)
		private Long id;
		
		private String name;
		private String email;
		private String department;
		private Double salary;
		private String designation;
		@OneToOne(mappedBy = "employee", cascade = CascadeType.ALL)
		private Profile profile;
		@OneToMany(mappedBy = "employee", cascade = CascadeType.ALL)
		private List<Projects> projects;
		
		/*
		 * @ManyToMany(fetch = FetchType.LAZY)
		 * 
		 * @JoinTable( name = "employee_skills", joinColumns = @JoinColumn(name =
		 * "employee_id"), inverseJoinColumns = @JoinColumn(name = "skill_id") ) private
		 * 
		 */	
		private Set<Skill> skills = new HashSet<>();
		public Long getId() {
			return id;
		}
		public void setId(Long id) {
			this.id = id;
		}
		public String getName() {
			return name;
		}
		public void setName(String name) {
			this.name = name;
		}
		public String getEmail() {
			return email;
		}
		public void setEmail(String email) {
			this.email = email;
		}
		public String getDepartment() {
			return department;
		}
		public void setDepartment(String department) {
			this.department = department;
		}
		public Double getSalary() {
			return salary;
		}
		public void setSalary(Double salary) {
			this.salary = salary;
		}
		public String getDesignation() {
			return designation;
		}
		public void setDesignation(String designation) {
			this.designation = designation;
		}
		public List<Projects> getProjects() {
			return projects;
		}
		public void setProjects(List<Projects> projects) {
			this.projects = projects;
		}
		
		
		
		
	    public Profile getProfile() {
			return profile;
		}
		public void setProfile(Profile profile) {
			this.profile = profile;
		}
		public void addProject(Projects project) {
		    projects.add(project);
		    project.setEmployee(this);
		}
}

