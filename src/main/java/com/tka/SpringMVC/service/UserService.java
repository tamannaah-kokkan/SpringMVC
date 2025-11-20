package com.tka.SpringMVC.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tka.SpringMVC.entity.User;
import com.tka.SpringMVC.repository.UserRepository;

@Service
public class UserService {

	
	@Autowired 
	UserRepository repository;
	public User loginUser(String username, String password) {
		
		User user = repository.findByUsernameAndPassword(username, password);
		return user;
		 
	}
	
}
