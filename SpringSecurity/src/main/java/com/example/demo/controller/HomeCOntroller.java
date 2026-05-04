package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeCOntroller {

	@GetMapping("/user")
	public String index() {
		return "index";
	}
	@GetMapping("/admin")
	public String home(){
		return "Admin";
	}
	/*
	 * @GetMapping("/login") public String login(){ return "login"; }
	 * 
	 * @GetMapping("/fail") public String fail(){ return "fail"; }
	 */
}
