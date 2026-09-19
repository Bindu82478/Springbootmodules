package com.ProjectKafka.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.ProjectKafka.Entity.Orderkafka;
import com.ProjectKafka.Service.OrderService;

@RestController
public class ordercontroller {
	@Autowired
	private OrderService service;

	@PostMapping("/orders")
	public String createOrder(@RequestBody Orderkafka order) {
		return service.createOrder(order);
	}
}
