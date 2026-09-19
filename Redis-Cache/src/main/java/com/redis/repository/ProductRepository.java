package com.redis.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.redis.entity.Product;
@Repository
public interface ProductRepository  extends JpaRepository<Product,Long>{

}
