package com.example.demo.dto;

import java.time.LocalDateTime;
import java.util.List;

public class CartDTO {

	
	Long id;
	userDTO user;
	
	List<CartItemDTOview> items;
	LocalDateTime createdAt = LocalDateTime.now();
	
	
	public List<CartItemDTOview> getItems() {
		return items;
	}
	public void setItems(List<CartItemDTOview> items) {
		this.items = items;
	}
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public userDTO getUser() {
		return user;
	}
	public void setUser(userDTO user) {
		this.user = user;
	}
	public LocalDateTime getCreatedAt() {
		return createdAt;
	}
	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}
	
}
