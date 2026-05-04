package com.example.demo.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="orderItems")
public class OrderItems {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
@Column(name="id")
	Long id;
@Column(name="qty")
	int qty;
@Column(name="price")
	double price;
	
	
@ManyToOne
@JoinColumn(name="order_id")
Order order;

@ManyToOne
@JoinColumn(name="product_id")
Product product;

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

public double getPrice() {
	return price;
}

public void setPrice(double price) {
	this.price = price;
}

public Order getOrder() {
	return order;
}

public void setOrder(Order order) {
	this.order = order;
}

public Product getProduct() {
	return product;
}

public void setProduct(Product product) {
	this.product = product;
}




}
