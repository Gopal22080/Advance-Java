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
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.QuizDTO;
import com.example.demo.service.quizService;

@RestController
@RequestMapping("/quiz")
public class QuizController {

	@Autowired
	quizService qservice;
	
	@PostMapping("/")
	public ResponseEntity<QuizDTO> create(@RequestBody QuizDTO dto) {
		QuizDTO created = qservice.create(dto);
		return new ResponseEntity<>(created,HttpStatus.CREATED);
		
	}
	
	 @GetMapping("/")
	    public ResponseEntity<List<QuizDTO>> list() {
	        return new ResponseEntity<>(qservice.list(), HttpStatus.OK);
	    }

	    @GetMapping("/{id}")
	    public ResponseEntity<QuizDTO> getById(@PathVariable int id) {
	        return new ResponseEntity<>(qservice.retrive(id), HttpStatus.OK);
	    }

	    @PutMapping("/{id}")
	    public ResponseEntity<QuizDTO> update(@RequestBody QuizDTO dto, @PathVariable int id) {
	        return new ResponseEntity<>(qservice.update(dto, id), HttpStatus.OK);
	    }

	    @DeleteMapping("/{id}")
	    public ResponseEntity<QuizDTO> delete(@PathVariable int id) {
	        return new ResponseEntity<>(qservice.destroy(id), HttpStatus.OK);
	    }
}
