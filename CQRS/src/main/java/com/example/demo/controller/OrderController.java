package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Order;
import com.example.demo.service.OrderService;

@RestController
public class OrderController {
	@Autowired
	private OrderService s;

	@PostMapping("/orders")
	public String createOrders(@RequestBody Order order) {
		return s.createOrder(order);
	}
}
