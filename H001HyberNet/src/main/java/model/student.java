package model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity	//2			//Ye class database table se related hai
@Table(name = "student")	//3	//Database me table ka exact naam (student) hai

							//Ye sab hibernate.cfg.xml + annotations ki wajah se hota hai.
public class student {

	//4 isme Column add kar
	//Java variable ka naam aur Database column ka naam connect karne ke liye
	
	
	
//5-	@Id Hibernate ko bolta hai:
	//	"Is number se har record ko pehchaan."
	@Id 		//Hibernate ko pata chale:	Yeh Primary Key hai
			// @ID nam ka anotacion hii he Jis bhii coloum pe rakhogee usko Primary kar dega
	@Column(name="id")
	int id;//1
	
	@Column(name="name")
	String name;
	
	@Column(name="email")
	String email;

	
	// 6- aane get Set kairu
	//8 aa baddha deta ne add karva mate add Student
	
	//7- Add Update nee Delete kariye
	
	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}
	
	
	
}

