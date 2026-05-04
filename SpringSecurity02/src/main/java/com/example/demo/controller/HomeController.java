package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.demo.model.User;
import com.example.demo.repo.UserRepo;

@Controller
public class HomeController {
	
	@Autowired
	UserRepo repo;
	
	@Autowired
	PasswordEncoder passwordEncoder;
	
	@GetMapping("/user")
	public String index() {
		return "index";
	}
	
	@GetMapping("/admin")
	public String admin() {
		return "Admin";
	}
	
	@GetMapping("/login")
	public String login() {
		return "login";
	}
	
	@GetMapping("/home")
	public String home() {
		return "home";
	}
	
	@GetMapping("/logout")
	public String logout() {
		return "logout";
	}
	
	@GetMapping("/fail")
	public String fail() {
		return "fail";
	}
	
	@GetMapping("/reg")
	public String reg(Model model) {
		model.addAttribute("user",new User());
		return "registration";
	}
	
	@PostMapping("/adduser")
	public String adduser(@ModelAttribute("user") User user) {
		//eeh 2 syso Sirf check karne k liye
		//System.out.println(user.getUsername());
		//System.out.println(passwordEncoder.encode(user.getPassword()));// isko convert kiya hash code me 
											// jo aayega ooh DETABASE me store hoga
		
		user.setPassword(passwordEncoder.encode(user.getPassword()));
		repo.save(user); // repo k throw sidha data base me bheja 
		return "redirect:reg";
	}
}
