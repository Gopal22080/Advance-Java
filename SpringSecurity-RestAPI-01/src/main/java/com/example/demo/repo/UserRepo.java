package com.example.demo.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.model.User;

public interface UserRepo extends JpaRepository<User, Integer>{
	
	public Optional<User> findByUsername(String username);//Login ke time user fetch hoga
	
	
}
//Yaha services nahi banaye kyuki focus sirf authentication pe hai, na ki full business logic pe