package com.example.demo.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.example.demo.dto.Productdto;

import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
@Tag(name="Productconytrooler", description="api for produtsc")
@RestController
@RestControllerAdvice
@RequestMapping("api/v1")
public class ProductController {
	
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
	
	public Productdto addProduct( @Valid @RequestBody Productdto product) {
		products.add(product);
		return product;
	}

	
	  @ExceptionHandler(Exception.class) public String handleException(Exception e)
	  { return e.getMessage(); }
	 
	@PutMapping("/products")
	public Productdto updateProduct(@Valid @RequestBody Productdto product) {
		for (int i = 0; i < products.size(); i++) {
			if (products.get(i).getId() == product.getId()) {
				products.set(i, product);  // update whole product
				return product;
			}
		}
		throw new RuntimeException("Product not found");
	}
	
	@PatchMapping("/products")
	public Productdto patchProduct(@RequestBody Productdto product) {
		for (int i = 0; i < products.size(); i++) {
			if (products.get(i).getId() == product.getId()) {
				Productdto existingProduct = products.get(i);
				if (product.getName() != null) {
					existingProduct.setName(product.getName());
				}
				if (product.getPrice() != 0) {
					existingProduct.setPrice(product.getPrice());
				}
				if (product.getDescription() != null) {
					existingProduct.setDescription(product.getDescription());
				}
				if (product.getCategory() != null) {
					existingProduct.setCategory(product.getCategory());
				}
				return existingProduct;
			}
		}
		throw new RuntimeException("Product not found");
	}

}
