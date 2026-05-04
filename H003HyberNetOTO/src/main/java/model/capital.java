package model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name="capital")
public class capital {

	@Column(name="id")
	int id;
	
	@Column(name="sname")
	String sname;
	
}
