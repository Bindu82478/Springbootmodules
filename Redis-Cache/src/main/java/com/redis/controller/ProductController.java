package com.redis.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.redis.entity.Product;
import com.redis.service.ProductService;

@RestController
public class ProductController {
	
	private ProductService ps;

	public ProductController(ProductService ps) {
		super();
		this.ps = ps;
	}
	@GetMapping("/products")
	public List<Product> getallproducts(){
		return ps.getallproducts();
	}
	
	@PostMapping("/products")
	public  String addproduct(@RequestBody Product p) {
		return ps.addproduct(p);
	}
	@GetMapping("/products/{id}")
	public Product getproductbyid(@PathVariable Long id) {
		return ps.getproductbyid(id);
		
	}
	
	@PutMapping("/troducts/{id}")
	public Product updateProfduct(@PathVariable Long id, @RequestBody Product p) {
	return ps.updateproductbyid(id, p)	;
	}
	
	@DeleteMapping("/troducts/{id}")
	public String updateProfduct(@PathVariable Long id) {
	return ps.deleteproductbyid(id);
	}
}
	
	

