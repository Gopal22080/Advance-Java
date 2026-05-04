package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpServletRequest;

//@Controller
//me jo return hota hai wo view name (JSP page) hota hai, direct text nahi.

@RestController

public class HomeController {

	
	@GetMapping("/")
	public String greet( HttpServletRequest request) {
		return "Hellow Gopal" + request.getSession().getId();
	}							// iske throw aapne token server pe dekh sakte hee
	  
	
}
