package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.demo.dto.ProductDTO;
import com.example.demo.service.ProductService;

@RestController
@RequestMapping("/product")
public class ProductController {

	@Autowired
	ProductService service;

	@PostMapping("/")
	public ResponseEntity<ProductDTO> create(@RequestBody ProductDTO dto) {
		ProductDTO created = service.create(dto);
		return ResponseEntity.ok(created);
	}

	@GetMapping("/")
	public ResponseEntity<List<ProductDTO>> list() {
		List<ProductDTO> list = service.list();
		return ResponseEntity.ok(list);
	}

	@GetMapping("/{id}")
	public ResponseEntity<ProductDTO> retrive(@PathVariable Long id) {
		ProductDTO product = service.retrive(id);
		return ResponseEntity.ok(product);
	}
	@PutMapping("/{id}")
	public ResponseEntity<ProductDTO> update(@RequestBody ProductDTO dto, @PathVariable Long id) {
		ProductDTO updated = service.update(dto, id);
		return ResponseEntity.ok(updated);
	}
	@DeleteMapping("/{id}")
	public ResponseEntity<String> delete(@PathVariable Long id) {
		service.delete(id);
		return ResponseEntity.ok("Product Deleted Successfully");
	}
	
	@GetMapping("category/{categoryId}")
	public ResponseEntity<List<ProductDTO>> getProductByCategory(@PathVariable Long categoryId){
		List<ProductDTO> products= service.findByCategory(categoryId);
		return new ResponseEntity<>(products, HttpStatus.OK);
		
	}
}