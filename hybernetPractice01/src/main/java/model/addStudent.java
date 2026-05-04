package model;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class addStudent {
public static void main(String[] args) {
	
	Student01 st = new Student01();
	st.setId(0);
	st.setName("Om");
	st.setEmail("om@gmail.com");
	
	Configuration cfg = new Configuration();
	cfg.configure("hybernet.cfg.xml");
	cfg.addAnnotatedClass(Student01.class);
	
	
	SessionFactory sf = cfg.buildSessionFactory();
	
	Session s = sf.openSession();
	
	Transaction tx = s.beginTransaction();
	
	s.persist(st);
	
	tx.commit();
	
}
	
}
