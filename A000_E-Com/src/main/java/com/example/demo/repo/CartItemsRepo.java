package com.example.demo.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.model.CartItems;

public interface CartItemsRepo extends JpaRepository<CartItems, Long> {
	List<CartItems> findByCartId(Long cartId);
}
