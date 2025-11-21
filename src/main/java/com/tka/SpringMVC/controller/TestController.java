package com.tka.SpringMVC.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.tka.SpringMVC.entity.User;
//import com.tka.SpringMVC.service.TestService;
import com.tka.SpringMVC.service.UserService;

@Controller
public class TestController {

//	@Autowired
//	TestService service;
	
	@Autowired
	UserService service;
	
	
	@RequestMapping("/")
	public String name() {
		return "login";
	}
	
	@PostMapping("/login-user")
	private String loginUser(@RequestParam String username, @RequestParam String password, Model model) {
//		System.out.println(username);
//		System.out.println(password);
//		if(username.equals("ram") && password.equals("123")) {
//			return "home";
//		}else {
//			model.addAttribute("message","Inavalid user or pass");
//			return "login";
//		}
		User dbUser = service.loginUser(username, password);
		if(dbUser!=null) {
			return "home";
		}else {
			model.addAttribute("message", "Invalid credentials");
			return "login";
		}
		
	}
	
	@RequestMapping("/register")
	public String registerPage() {
		return "registerPage";
	}

		
//		@RequestMapping("/sign-up")
//		private String signUpUser(@RequestParam String name,
//                @RequestParam int age,
//                @RequestParam String username,
//                @RequestParam String password,
//                Model model) {
//			
//			  User user = new User();
//			    user.setName(name);
//			    user.setAge(age);
//			    user.setUsername(username);
//			    user.setPassword(password);
//			    
//			    boolean isSaved = service.signUpUser(user);
//			    
//			    if (isSaved) {
//			        model.addAttribute("message", "Signup successful! Please login.");
//			        return "login";
//			    } else {
//			        model.addAttribute("message", "Signup failed. Please check your details.");
//			        return "signup";
//			    }
//			    
//		}
//		
//	
}
  