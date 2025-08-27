package com.tka.client;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class SelectOperation {

	public static void main(String[] args) {
		
		Configuration config = new Configuration();
		config.configure("hibernate.cfg.xml");
		config.addAnnotatedClass(Student.class);
		
		
		//Create sessionFactory
		SessionFactory factory = config.buildSessionFactory();
		
		//Create session
		Session session = factory.openSession();
		
		//Select * from Student where roll = 1
		Student s1 = session.load(Student.class, 3);
		
		System.out.println(s1);

	}

}
