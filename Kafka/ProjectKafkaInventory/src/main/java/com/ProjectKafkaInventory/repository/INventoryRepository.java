package com.ProjectKafkaInventory.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ProjectKafkaInventory.entity.InventoryKafka;

@Repository
public interface INventoryRepository extends JpaRepository<InventoryKafka, Long>{

}
