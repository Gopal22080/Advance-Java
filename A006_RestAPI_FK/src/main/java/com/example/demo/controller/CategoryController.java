package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.Categorys;
import com.example.demo.service.CategoryService;

@RestController
@RequestMapping("/categorys")
public class CategoryController {

	@Autowired
	CategoryService cdao;
	@PostMapping("/")
	public ResponseEntity<Categorys> create(@RequestBody Categorys c) {
		Categorys createdCat=cdao.create(c);
 		return new ResponseEntity<>(createdCat,HttpStatus.OK);		
	}

	@GetMapping("/")
	public ResponseEntity<List<Categorys>> list() {
		List<Categorys> all = cdao.list();
		return new ResponseEntity<>(all,HttpStatus.OK);
	}

	
}