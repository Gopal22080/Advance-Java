package model;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class deleteStudent {

	public static void main(String[] args) {
		
		
		Configuration cfg = new Configuration();
		cfg.configure("hybernet.cfg.xml"); 
		cfg.addAnnotatedClass(student.class); 					
		
		SessionFactory sf = cfg.buildSessionFactory();
		Session s = sf.openSession();
		Transaction tx = s.beginTransaction();
		
	student st =s.find(student.class, 1);
	
	s.remove(st);

	tx.commit();
	}
}
