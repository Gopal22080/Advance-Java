package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.RoleDTO;
import com.example.demo.service.RoleService;
import com.example.demo.service.UserService;

@RestController
@RequestMapping("/roles")
public class RoleController {

	@Autowired
    UserService uservice;
	
	@Autowired
	RoleService service;

   
	@PreAuthorize("hasRole('ADMIN')")// only admin role vale ko hii access milega
	@PostMapping("/")
	public ResponseEntity<RoleDTO> create(@RequestBody RoleDTO dto) {
		RoleDTO createRole = service.create(dto);
		return new ResponseEntity<>(createRole, HttpStatus.CREATED);	
	}
	
	@PreAuthorize("hasAnyRole('ADMIN','USER')")
	@GetMapping("/")
	public ResponseEntity<List<RoleDTO>> list() {
		List<RoleDTO> roles = service.list();
		return new ResponseEntity<>(roles, HttpStatus.OK);
	}

	@PreAuthorize("hasRole('ADMIN')")
	@GetMapping("/{id}")
	public ResponseEntity<RoleDTO> retrive(@PathVariable("id") Long id) {
		RoleDTO role = service.retrive(id);
		return new ResponseEntity<>(role, HttpStatus.CREATED);
	}
	
	@PreAuthorize("hasRole('ADMIN')")
	@PutMapping("/{id}")
	public ResponseEntity<RoleDTO> update(@RequestBody RoleDTO dto, @PathVariable("id") Long id) {
		RoleDTO updateRole = service.update(dto, id);
		return new ResponseEntity<>(updateRole, HttpStatus.CREATED);
	}
	
	@PreAuthorize("hasRole('ADMIN')")
	@DeleteMapping("/{id}")
	public ResponseEntity delete(@PathVariable("id") Long id) {
		service.delete(id);
		return new ResponseEntity("Deleted Successfully",HttpStatus.OK);
	}	
}
