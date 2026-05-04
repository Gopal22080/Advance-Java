package com.example.demo.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class ProductDTO {

	 private Long id;
	 private String name;
	 private BigDecimal price;
	 private Integer Stockqty;
	 private String image;
	 private CategoryDTO category;
	 private boolean isActive=true;
	 private LocalDateTime createdAt = LocalDateTime.now();
	 
	 public Long getId() {
		 return id;
	 }
	 public void setId(Long id) {
		 this.id = id;
	 }
	 public String getName() {
		 return name;
	 }
	 public void setName(String name) {
		 this.name = name;
	 }
	 public BigDecimal getPrice() {
		 return price;
	 }
	 public void setPrice(BigDecimal price) {
		 this.price = price;
	 }
	 public Integer getStockqty() {
		 return Stockqty;
	 }
	 public void setStockqty(Integer stockqty) {
		 Stockqty = stockqty;
	 }
	 public String getImage() {
		 return image;
	 }
	 public void setImage(String image) {
		 this.image = image;
	 }
	 public CategoryDTO getCategory() {
		 return category;
	 }
	 public void setCategory(CategoryDTO category) {
		 this.category = category;
	 }
	 public boolean isActive() {
		 return isActive;
	 }
	 public void setActive(boolean isActive) {
		 this.isActive = isActive;
	 }
	 public LocalDateTime getCreatedAt() {
		 return createdAt;
	 }
	 public void setCreatedAt(LocalDateTime createdAt) {
		 this.createdAt = createdAt;
	 }
	 
	 
}