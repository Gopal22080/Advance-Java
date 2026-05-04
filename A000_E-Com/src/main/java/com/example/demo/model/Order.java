package com.example.demo.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "orders")
public class Order {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	private Long id;

	@ManyToOne
	//One user ke multiple addresses hote hain to yaha @OneToMany aana chahiye na?
//Relation hamesha current entity ke point of view se likhte hain.
//aapne Order me bna rahe he  tooh isme multiple order ka single user bhii ho sakta he
	//ohk 
	@JoinColumn(name="user_id")
	private User user;
	
	@Column(name = "paymentId")
	private String paymentId;
	
	@Column(name="totalAmount")
	private BigDecimal totalAmount;
	
	@ManyToOne
	//Ek user ke multiple addresses ho sakte hain: Home/office/village
	@JoinColumn(name="address_id")
	private Address address;

	
	// Enum ko database me store karne ke liye @Enumerated use hota hai
	// EnumType.STRING ka matlab hai ki enum ka naam (COD, UPI, CARD) DB me store hoga

	@Enumerated(EnumType.STRING)
	private PaymentType  paymentType;
	
	// OrderStatus enum ko bhi STRING form me store kar rahe hai

	@Enumerated(EnumType.STRING)
	private OrderStatus orderStatus;
	
	
	@OneToMany(mappedBy = "order")
	List<OrderItems> items;
	
	private LocalDateTime cratedAt = LocalDateTime.now();
	
	
	public BigDecimal getTotalAmount() {
		return totalAmount;
	}

	public void setTotalAmount(BigDecimal totalAmount) {
		this.totalAmount = totalAmount;
	}

	public List<OrderItems> getItems() {
		return items;
	}

	public void setItems(List<OrderItems> items) {
		this.items = items;
	}

	public LocalDateTime getCratedAt() {
		return cratedAt;
	}

	public void setCratedAt(LocalDateTime cratedAt) {
		this.cratedAt = cratedAt;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getPaymentId() {
		return paymentId;
	}

	public void setPaymentId(String paymentId) {
		this.paymentId = paymentId;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	public Address getAddress() {
		return address;
	}

	public void setAddress(Address address) {
		this.address = address;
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
	
	
}