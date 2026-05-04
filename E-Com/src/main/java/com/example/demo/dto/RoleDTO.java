package com.example.demo.dto;

import java.time.LocalDateTime;

public class RoleDTO {

	Long id;
	String name;
	LocalDateTime createdAt = LocalDateTime.now();
	//LocalDateTime-Ye ek saath date bhi store karta hai aur time bhi|
	//createdAt-Ye sirf ek variable name hai. Matlab:Ye record kab create hua tha?
	
	public String getName() {
		return name;
	}
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public void setName(String name) {
		this.name = name;
	}
	public LocalDateTime getCreatedAt() {
		return createdAt;
	}
	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}
		
}
