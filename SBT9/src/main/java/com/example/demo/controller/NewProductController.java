package com.example.demo.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.Productdto;

import io.swagger.v3.oas.annotations.responses.ApiResponse;
import jakarta.validation.Valid;
@RestController
@RequestMapping("api/v2")
public class NewProductController {
	List<Productdto> products= new ArrayList<>();
	@GetMapping("/hello")
	@ApiResponse(description = "Get all products in list added hello get", responseCode = "200")
	
	public String hello() {
		return "Hello World";
		// return ResponseEntity.ok("Hello World");
	}
	
	@GetMapping("/products")
	@ApiResponse(description = "Get all products in list added", responseCode = "200")
	
	public List<Productdto> getProducts() {
		return products;
	}
	@PostMapping("/products")
	@ApiResponse(description = "add  all products and product in list added", responseCode = "200")
	
	public Productdto addProduct(@Valid @RequestBody Productdto product) {
		products.add(product);
		return product;
	}

}
