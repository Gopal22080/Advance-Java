package com.example.demo.service;

import com.example.demo.dto.CartDTO;
import com.example.demo.model.User;

public interface CartService {

	
	public CartDTO create (CartDTO dto);
	public CartDTO cartByUser(User user);
	public void delete(Long id);
	
}
