package com.example.demo.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.demo.dto.Product;

@FeignClient(name="mocroservice-1")
public interface OrderFeignClient {
	@GetMapping("/products/{id}")
	public Product getProductById(@PathVariable int id) ;

}
