package com.example.demo.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.model.Product;

public interface ProductRepo extends JpaRepository<Product, Long> {

	List<Product> findByUser_Id(Long userId); // Just practice
	
	List<Product> findByCategoryId(Long categoreyId);
	
	
}
