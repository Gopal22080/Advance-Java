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
@Table(name = "orders")
public class Order {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	Long id;
	@Column(name = "paymentId")
	String paymentId;

	@ManyToOne
	//One user ke multiple addresses hote hain to yaha @OneToMany aana chahiye na?
//Relation hamesha current entity ke point of view se likhte hain.
//aapne Order me bna rahe he  tooh isme multiple order ka single user bhii ho sakta he
	//ohk 
	@JoinColumn(name="user_id")
	User user;
	
	@ManyToOne
	//Ek user ke multiple addresses ho sakte hain: Home/office/village
	@JoinColumn(name="address_id")
	Address address;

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
	
	
}