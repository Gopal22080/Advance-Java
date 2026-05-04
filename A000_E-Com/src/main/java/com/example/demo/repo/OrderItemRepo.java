package com.example.demo.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.model.OrderItems;

public interface OrderItemRepo extends JpaRepository<OrderItems, Long> {
	
	  List<OrderItems> findByOrderId(Long orderId);
}
