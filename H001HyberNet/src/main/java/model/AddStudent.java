package model;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class AddStudent {

	//9 main kyu ki hum aabhii core me kar rahe hee
	public static void main(String[] args) {
		
		
		//10 Student no object banav 
		
		student st = new student();
		// id autoIncrement he
		st.setId(1);
		st.setName("Darshan2"); 	// idhar esa karo form se le k aaye and yaha pe Store kar diya
		st.setEmail("darshan2@gmail.com");
		
		//11 iske liye bhi letest version cahiye
		
		//12 org.hybernate.cfg
		Configuration cfg = new Configuration(); //Ye object Hibernate ko start karne ka first step hai		
		cfg.configure("hybernet.cfg.xml"); //Is file se details padh lo
		cfg.addAnnotatedClass(student.class); //Ye wali class Entity hai, isko database se jodna 
													//@Entity@Table @Id @Column
		
		
		
		SessionFactory sf = cfg.buildSessionFactory();//Ye factory Session banane ke kaam aati hai
		
		Session s = sf.openSession();//Database ke saath actual connection open hua
		
		Transaction tx = s.beginTransaction();//Ab database me kaam start ho raha ha
		
//14		//s.persist(st);//java object ne database ma save kairu
		
			s.merge(st); // update
		
		
		tx.commit();//Jo kaam kiya hai usko final kar diya
		
	}
	//13 ma Full flow
	/*Hibernate start hua → DB details li →
	 *  Entity jodi → Connection bana →
	 *   Transaction start → Data save → 
	 *   Confirm
	 */
	
}
