package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.StudentModel;
import com.example.demo.service.StudentService;

import jakarta.validation.Valid;

@RestController
public class StudentController {

	@Autowired
	private StudentService service;

	@PostMapping("/students")
	public ResponseEntity<StudentModel> create(@Valid @RequestBody StudentModel st) {

		StudentModel createStudent = service.create(st);

		return new ResponseEntity<>(createStudent, HttpStatus.CREATED);
	}
	
	@GetMapping("students")
	public ResponseEntity<List<StudentModel>> get() {
		List<StudentModel> students = service.read();
		return new ResponseEntity<>(students,HttpStatus.OK);
		
	}
	
	/*
	 * {id} dynamic hai Yaha jo bhi number likhoge postman — wo method me aayega.
	 * 
	 */
	@GetMapping("students/{id}")
	public ResponseEntity<StudentModel> retriveEntity(@PathVariable("id") int id) {
		/* @PathVariable("id")
		 * URL me jo 1 hai /students/1 Wo automatically id variable me aa jata hai.
		 */	
		 StudentModel students = service.retrive(id); 
			/*service.retrive(id)
			 * Controller → Service ko bol raha hai 
			 * “Bhai database me ja aur id=1 ka student la 
			 */	return new ResponseEntity<>(students,HttpStatus.OK);
		
	}
	
	
	@PutMapping("students/{id}")
	public ResponseEntity<StudentModel> update(@RequestBody StudentModel st,@PathVariable int id) {
		
		 StudentModel students = service.update(st, id); 
			return new ResponseEntity(students,HttpStatus.CREATED);
		
	}
	
	@DeleteMapping("students/{id}")
	public ResponseEntity<String> delete(@PathVariable int id) {
		service.destroy(id);
			return ResponseEntity.ok("Student Deleted");
		
	}
	
}

