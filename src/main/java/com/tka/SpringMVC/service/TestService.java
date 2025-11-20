//package com.tka.SpringMVC.service;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//
//import com.tka.SpringMVC.dao.TestDao;
//import com.tka.SpringMVC.entity.User;
//
//@Service
//public class TestService {
//	
//	@Autowired
//	private TestDao dao;
//
//	public boolean signUpUser(User user) {
//		
//		boolean isSaved = false;
//		
//		if (user.getUsername() != null && user.getPassword() != null &&
//	            !user.getUsername().isEmpty() && !user.getPassword().isEmpty()) {
//
//	            isSaved = dao.signUpUser(user);
//	        } else {
//	            System.out.println("Username or password missing!");
//	        }
//
//	        return isSaved;
//
//		
//	}
//
//}
//
//
