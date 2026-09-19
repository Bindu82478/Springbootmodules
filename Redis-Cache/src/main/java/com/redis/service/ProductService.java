package com.redis.service;

import java.util.List;

import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import com.redis.entity.Product;
import com.redis.repository.ProductRepository;

@Service
public class ProductService {
	private final ProductRepository repo;

	public ProductService(ProductRepository repo) {
		super();
		this.repo = repo;
	}
	
	
	public List<Product> getallproducts() {
		return repo.findAll();
	}
	
	public String addproduct(Product p) {
		repo.save(p);
		return "product added successfully";
	}
	@Cacheable(value="products", key="#id")
	public Product getproductbyid(Long id) {
		System.out.println("fetching by id from db;"+id);
		return repo.findById(id).orElse(null);
	}
	
	@CacheEvict(value="products", key="#id")
	public Product updateproductbyid(Long id, Product updated) {
Product t=repo.findById(id).orElseThrow();
t.setPrice(updated.getPrice());
		return repo.save(t);
	}

	
	@CacheEvict(value="products", key="#id")
	public String deleteproductbyid(Long id) {


		
				repo.deleteById(id);
				return  "product deleted successfiully";
	}
}
