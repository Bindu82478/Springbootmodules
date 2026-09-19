package com.example.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.NativeQuery;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.demo.entity.Product;
import com.example.demo.projection.ProductView;

@Repository
public interface ProductRepository  extends JpaRepository<Product, Long>{
	
	List<Product> findByName(String name);
	// select * from product where name = ?;
	
	List<Product> findByPriceGreaterThan(Double price);
	// select * from product where price > ?;
	
	List<Product> findByNameContaining(String name);
	// select * from product where name like %?%;
	
	List<Product> findByCategoryAndPriceLessThan(String category, Double price);
	// select * from product where category = ? and price < ?;
	//JPQL = Java Persistence Query Language
		@Query("SELECT p FROM Product p WHERE p.price > :price")
		List<Product> findProductsByPriceGreaterThan(@Param("price") Double price);
		
		
		//@NativeQuery(value= "SELECT * FROM products WHERE category = :category")
		@Query(value = "SELECT * FROM products WHERE category = :category", nativeQuery = true)
		List<Product> findProductsByCategory(@Param("category") String category);
		
		//Projection
		List<ProductView> findByPriceLessThan(Double price);
		// select name, price from products where price < ?;
}
