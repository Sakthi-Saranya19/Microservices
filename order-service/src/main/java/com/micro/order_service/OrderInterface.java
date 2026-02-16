package com.micro.order_service;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient("PRODUCT-SERVICE/productService")
public interface OrderInterface {

	@GetMapping("/products/{id}")
	public Product getProductById(@PathVariable int id);
	
	@PutMapping("/updateStock/{id}")
	public void stockUpdate(@PathVariable int id,@RequestParam int currentStock);
	
}
