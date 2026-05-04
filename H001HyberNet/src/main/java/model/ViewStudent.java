package model;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class ViewStudent {

	
	public static void main(String[] args) {
		
		
		Configuration cfg = new Configuration();
		cfg.configure("hybernet.cfg.xml"); 
		cfg.addAnnotatedClass(student.class); 					
		
		SessionFactory sf = cfg.buildSessionFactory();
		Session s = sf.openSession();
		Transaction tx = s.beginTransaction();
		
		
		//Id thii view karva mate
//		student st = s.find(student.class, 1); // view karva mate
	
	//	System.out.println(st.getId()+" "+st.getName()+" "+st.getEmail());
		
		
		// All deta ne view karva mate 
		List<student> st = s.createQuery("from student").list();
		for (student student : st) {
			
			System.out.println(student.getId()+" "+student.getName()+" "+student.getEmail());

		}
		
		
	}
}
