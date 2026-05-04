package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.demo.dto.CategoryDTO;
import com.example.demo.service.CategoryService;

@RestController
@RequestMapping("category")
public class CategoryController {
	
	@Autowired
	CategoryService service;

	@PostMapping("/")
	public ResponseEntity<CategoryDTO> create(@RequestBody CategoryDTO dto) {
		CategoryDTO created = service.create(dto);
		return ResponseEntity.ok(created);
	}

	@GetMapping("/")
	public ResponseEntity<List<CategoryDTO>> list() {
		List<CategoryDTO> list = service.list();
		return ResponseEntity.ok(list);
	}

	@GetMapping("/{id}")
	public ResponseEntity<CategoryDTO> retrive(@PathVariable Long id) {
		CategoryDTO category = service.retrive(id);
		return ResponseEntity.ok(category);
	
	}

	@PutMapping("/{id}")
	public ResponseEntity<CategoryDTO> update(@RequestBody CategoryDTO dto, @PathVariable Long id) {
		CategoryDTO updated = service.update(dto, id);
		return ResponseEntity.ok(updated);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<String> delete(@PathVariable Long id) {
		service.delete(id);
		return ResponseEntity.ok("Category Deleted Successfully");
	}

}