package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.reactive.function.client.WebClient;

import com.example.demo.dto.Product;
import com.example.demo.feign.OrderFeignClient;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;

@RestController
public class OrderController {
	
	private final WebClient webClient;
	private final OrderFeignClient feignClient;
	public OrderController(WebClient.Builder webClientBuilder, OrderFeignClient feignClient) {
		this.webClient = webClientBuilder.build();
		this.feignClient = feignClient;
	}
	
	@GetMapping("/orders/product/{id}")
	public String PlaceOrder(@PathVariable int id) {
//	    return restTemplate.getForObject(
//	            "http://microservice1/api/products/" + id,
//	            Product.class
//	        );

//		return webClient.get()
//		        .uri("http://microservice1/api/products/" + id)
//		        .retrieve()
//		        .bodyToMono(Product.class)
//		        .block();

Product p = feignClient.getProductById(id);
		
		System.out.println("Product retrieved with Id: " + p.getId());
		return "Order placed for product: " + p.getName() + " with price: " + p.getPrice();
		}

	@GetMapping("/orders/circuit/{id}")
	@CircuitBreaker(name = "mocroservice-1", fallbackMethod = "fallbackGetOrderById")
	public Product getOrderByCircuit(@PathVariable int id) {
		return feignClient.getProductById(id);
	}
	public String fallbackGetOrderById(int id, Exception t) {
		System.out.println("Fallback executed: " + t.getMessage());
		return "Circuit breaker fallback: Unable to retrieve product with id: " + id;
	}
}
