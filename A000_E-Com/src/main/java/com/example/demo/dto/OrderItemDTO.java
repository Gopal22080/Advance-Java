package com.example.demo.dto;

import java.math.BigDecimal;

import com.example.demo.model.Order;
import com.example.demo.model.Product;


public class OrderItemDTO {
	private Long id;
	private int qty;
	private BigDecimal price;
	private OrderDTO order;
	private ProductDTO product;
	
	
	public OrderDTO getOrder() {
		return order;
	}
	public void setOrder(OrderDTO order) {
		this.order = order;
	}
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public int getQty() {
		return qty;
	}
	public void setQty(int qty) {
		this.qty = qty;
	}
	public BigDecimal getPrice() {
		return price;
	}
	public void setPrice(BigDecimal price) {
		this.price = price;
	}
	public ProductDTO getProduct() {
		return product;
	}
	public void setProduct(ProductDTO product) {
		this.product = product;
	}
	
}
