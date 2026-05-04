package com.example.demo.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.model.Cart;
import com.example.demo.model.User;

import java.util.List;


public interface cartRepo extends JpaRepository<Cart, Long>{

	Cart findByUser(User user);
}
