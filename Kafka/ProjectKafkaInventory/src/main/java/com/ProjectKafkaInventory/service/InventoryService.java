package com.ProjectKafkaInventory.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.ProjectKafkaInventory.dto.Order;
import com.ProjectKafkaInventory.entity.InventoryKafka;
import com.ProjectKafkaInventory.repository.INventoryRepository;

@Service
public class InventoryService {
	private final INventoryRepository repo;

	private final KafkaTemplate<String, Object> kafkaTemplate;

	public InventoryService(INventoryRepository repo, KafkaTemplate<String, Object> kafkaTemplate) {
		super();
		this.repo = repo;
		this.kafkaTemplate = kafkaTemplate;
	}

	@KafkaListener(topics = "order-created-kafka")
	public void reserveInventory(Order order) {
		InventoryKafka inventory = repo.findById(order.getProductId()).get();
		
		if (inventory.getQuantity() >= order.getQuantity()) {
			inventory.setQuantity(inventory.getQuantity() - order.getQuantity()); // 10-2
			repo.save(inventory); // 8
			kafkaTemplate.send("inventory-reserved-kafka", order);
			System.out.println("Inventory reserved for order: " + order.getId());
		} else {
			System.out.println("Quantity not available for order: " + order.getId());
			kafkaTemplate.send("quantity-not-available", order); // trigger cancel
		}
	}

	// Compensation method
	@KafkaListener(topics = "payment-failed-kafka")
	public void releaseInventory(Order order) {
		System.out.println("Releasing inventory for order: " + order.getId());
		InventoryKafka inventory = repo.findById(order.getProductId()).get();

		inventory.setQuantity(inventory.getQuantity() + order.getQuantity()); //8 + 2
		repo.save(inventory); //10

		kafkaTemplate.send("inventory-released-kafka", order);
	}
}
