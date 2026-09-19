package com.ProjectKafkaPayment.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ProjectKafkaPayment.entity.PaymentKafka;

@Repository
public interface PaymentRepository extends JpaRepository<PaymentKafka, Long>{

}
