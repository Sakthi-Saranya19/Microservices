package com.micro.order_service;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class OrderService {
	
	@Autowired
	OrderRepo orderRepo;
	
	@Autowired
	OrderInterface orderInterface;
	
	
	public ResponseEntity<String> createOrder(OrderReq orderReq) {
		
		Product product=orderInterface.getProductById(orderReq.productId);
		
		Orders order=new Orders();
		order.setOrderDate(LocalDate.now());
		order.setProductId(product.getId());
		order.setQuantity(orderReq.getQuantity());
		order.setTotalAmount(orderReq.getQuantity()*product.getPrice());
		orderRepo.save(order);
		orderInterface.stockUpdate(orderReq.productId,product.getStock()-order.getQuantity());
		return new ResponseEntity<String>("Success",HttpStatus.CREATED);
		
	}


	public List<Orders> getOrders() {
		// TODO Auto-generated method stub
		return orderRepo.findAll();
	}


	public Orders getOrderById(int id) {
		// TODO Auto-generated method stub
		return orderRepo.findById(id).get();
	}

}
