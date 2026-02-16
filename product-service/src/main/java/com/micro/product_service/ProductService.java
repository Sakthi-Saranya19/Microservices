package com.micro.product_service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ProductService {

	@Autowired
	ProductRepo productRepo;
	
	public List<Product> getProducts() {
		
		return productRepo.findAll();
	}

	public Product getProductById(int id) {
		// TODO Auto-generated method stub
		return productRepo.findById(id).get();
	}

	public void updateStock(Product product) {
		// TODO Auto-generated method stub
		productRepo.save(product);
	}

}
