package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Product;
import com.example.demo.projection.ProductView;
import com.example.demo.repository.ProductRepository;

@Service
public class Productservice {
@Autowired
	private ProductRepository pr;

public Productservice(ProductRepository pr) {
	super();
	this.pr = pr;
}

public List<Product> getallproducts()
{
	//select * from products
	return pr.findAll();
	}
public String addproduct(Product product) {
	pr.save(product);
	return "product added successfully";
	//interst product in to table values(?,?,?,?)
	
}


public String updateproduct(Long id,Product p) {
	/*
	 * if(!pr.existsById(p.getId())) { return "produvct not found"; } pr.save(p);
	 * return "product updated successfully";
	 */
	if(pr.existsById(id)) {
		p.setId(id);
		pr.save(p);//update product set name=? price=? quantity=?
		return  "product updated successfully";
	}else {

	return "produvct not found";
	}
}



//Projection
	public List<ProductView> getProductsByPriceLessThan(Double price) {
		return pr.findByPriceLessThan(price);
		// select name, price from products where price < ?;
	}

public String dleteproduct(Long id) {
	
	if(!pr.existsById(id)) {
		return "product not found";
	}
	pr.deleteById(id);
	return "product deletedsuccessfully";
}
//Pagination
	public List<Product> getProductsByPage(int pageNo, int pageSize) {
		Pageable pageRequest = PageRequest.of(pageNo, pageSize);
		Page<Product> page = pr.findAll(pageRequest);
		return page.getContent();
	}
	
	

}
