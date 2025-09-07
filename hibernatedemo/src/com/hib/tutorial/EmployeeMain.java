package com.hib.tutorial;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class EmployeeMain {

	public static void main(String[] args) {

		Configuration cfg = new Configuration();
		SessionFactory sessionFactory = cfg.buildSessionFactory();
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		Employee emp = new Employee();
		emp.setId(1);
		emp.setFirstName("Ananthi");
		emp.setLastName("Rajasankar");
		session.save(emp);
		tx.commit();
		session.close();
		
		
	}
	
}
