package com.ProjectKafka.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.ProjectKafka.service.OrderProducer;

@RestController
public class OrderController {
	@Autowired
	private OrderProducer orderProducer;
	
	@GetMapping("/order/{event}")
	public String createOrder(@PathVariable String event) {
		return orderProducer.sendOrderEvent(event);
	}
}
