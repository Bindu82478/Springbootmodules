package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.querydsl.binding.QuerydslPredicate;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Product;
import com.example.demo.projection.ProductView;
import com.example.demo.service.Productservice;

@RestController
public class Productcontroller {
	
	@Autowired
	private  Productservice ps;
	
	@GetMapping("/products")
	public List<Product> getproducts() {
		return ps.getallproducts();
	}
	
	@PostMapping("/products")
	public String addproduct(@RequestBody Product p) {
		
		return ps.addproduct(p);
	}
	@DeleteMapping("/Products")
	public String deleteprouct(@RequestParam Long id) {
		
		return ps.dleteproduct(id);
	}
	@PutMapping("products/{id}")
	public String upadteproduct( @PathVariable Long  id, Product p) {
		return ps.updateproduct(id, p);
	}
	@GetMapping("/products/pagination")
	public List<Product> getProductsByPagination(@RequestParam int page, @RequestParam int size) {
		return ps.getProductsByPage(page, size);
	}
	
	//Projection
		@GetMapping("/products/projection")
		public List<ProductView> getProductsByPriceLessThan(@RequestParam Double price) {
			return ps.getProductsByPriceLessThan(price);
		}
}
