package com.ProjectKafka.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ProjectKafka.Entity.Orderkafka;


@Repository
public interface OrderRepository extends JpaRepository<Orderkafka,  Long> {
	
	
}
