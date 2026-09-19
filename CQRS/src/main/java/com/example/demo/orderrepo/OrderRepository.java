package com.example.demo.orderrepo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.entity.Order;

@Repository
public interface OrderRepository  extends JpaRepository<Order, Long>{ 

}
