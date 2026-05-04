package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.service.CategoryService;

@RestController
@RequestMapping("category")
public class CategoryCOntroller {
	
	@Autowired
	CategoryService service;
	
	public void create() {
		
		
		
	}
	
  }
