package com.micro.product_service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin
@RequestMapping("/productService")
public class ProductController {

	@Autowired
	ProductService productService;
	
	@GetMapping("/products")
	public List<Product> getProducts(){
		
		return productService.getProducts();
		
	}
	
	@GetMapping("/products/{id}")
	public Product getProductById(@PathVariable int id){
		
		return productService.getProductById(id);
		
	}
	
	@PutMapping("/updateStock/{id}")
	public void stockUpdate(@PathVariable int id,@RequestParam int currentStock) {
		
		Product product=getProductById(id);
		product.setStock(currentStock);
		productService.updateStock(product);
	}
}

