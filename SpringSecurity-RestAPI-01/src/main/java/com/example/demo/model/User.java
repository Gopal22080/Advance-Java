package com.example.demo.model;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;

@Entity
@Table(name="user")
public class User {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	int id;
	String username;
	String password;
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	 

	//// Many users ↔ many roles relation
	// Ek user ke multiple roles ho sakte hai (ADMIN, USER)
	@ManyToMany(fetch = FetchType.EAGER)//Jab user aayega → roles bhi saath me aayenge
	//Fetch = data ko database se uthana (laana)
	//EAGER = sab lana 
	
	
	
	@JoinTable(
			//Join table banega DB me jiska naam "role_user" hoga

			name = "role_user",
			joinColumns = @JoinColumn(name="uid"),        // Ye column USER table ki id ko refer karega

			inverseJoinColumns = @JoinColumn(name="rid")        // Ye column ROLE table ki id ko refer karega

			)
List<Role> roles;

	public List<Role> getRoles() {
		return roles;
	}
	public void setRoles(List<Role> roles) {
		this.roles = roles;
	}	
	
}
