package com.example.demo.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import com.example.demo.model.OrderStatus;
import com.example.demo.model.PaymentType;

public class OrderDTO {
	
	private Long id;
	private userDTO user;
	private AddressDTO address;
	private PaymentType paymentType;
	private OrderStatus orderStatus = OrderStatus.PENDING;
	
	List<OrderItemDTOview> items;
	
	private String paymentId;
	
	private BigDecimal totalAmount;
	
	private LocalDateTime createdAt = LocalDateTime.now();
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
	public String getPaymentId() {
		return paymentId;
	}
	public void setPaymentId(String paymentId) {
		this.paymentId = paymentId;
	}
	public BigDecimal getTotalAmount() {
		return totalAmount;
	}
	public void setTotalAmount(BigDecimal totalAmount) {
		this.totalAmount = totalAmount;
	}
	public AddressDTO getAddress() {
		return address;
	}
	public void setAddress(AddressDTO address) {
		this.address = address;
	}
	public LocalDateTime getCreatedAt() {
		return createdAt;
	}
	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}
	public PaymentType getPaymentType() {
		return paymentType;
	}
	public void setPaymentType(PaymentType paymentType) {
		this.paymentType = paymentType;
	}
	public OrderStatus getOrderStatus() {
		return orderStatus;
	}
	public void setOrderStatus(OrderStatus orderStatus) {
		this.orderStatus = orderStatus;
	}
	public List<OrderItemDTOview> getItems() {
		return items;
	}
	public void setItems(List<OrderItemDTOview> items) {
		this.items = items;
	}
	
	
}
