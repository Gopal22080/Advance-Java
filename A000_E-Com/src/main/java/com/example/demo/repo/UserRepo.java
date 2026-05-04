package com.example.demo.repo;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.model.User;

public interface UserRepo extends JpaRepository<User, Long>{

Optional<User> findByName (String User);
	
	List<User> findByRoleId(Long roleId);
	
}
