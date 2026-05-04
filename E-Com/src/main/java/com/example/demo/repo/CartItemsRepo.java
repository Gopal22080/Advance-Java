package com.example.demo.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.model.CartItems;

public interface CartItemsRepo extends JpaRepository<CartItems, Long> {

}
