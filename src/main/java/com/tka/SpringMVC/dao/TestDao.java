package com.tka.SpringMVC.dao;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.tka.SpringMVC.entity.User;

@Repository
public class TestDao {
	
	@Autowired
	SessionFactory factory;

	public boolean signUpUser(User user) {
		
		boolean isSaved = false;
		Session session = factory.openSession();
		session.beginTransaction();
		
		if (user != null) {
			session.save(user);
			session.getTransaction().commit();
			isSaved = true;
		} else {
			System.out.println("User object is null. Cannot save.");
			isSaved = false;
		}
		
		session.close();
		return isSaved;
		
		
	}

}
