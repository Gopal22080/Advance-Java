package com.example.demo.controller;

import java.util.List;

import org.modelmapper.ModelMapper;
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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.AddressDTO;
import com.example.demo.dto.userDTO;
import com.example.demo.model.Address;
import com.example.demo.service.AddressService;
import com.example.demo.service.UserService;

@RestController
@RequestMapping("address")
public class AddressController {

	@Autowired
	AddressService service;
	
	@Autowired
	UserService uservice;
	
	@Autowired
	ModelMapper mapper;
	
	
	
	@PostMapping("/")
	public ResponseEntity<AddressDTO> create(@RequestBody AddressDTO dto,@RequestParam("user") Long uid){
		userDTO user = uservice.retrive(uid);
		dto.setUser(user);
		AddressDTO adrs = service.create(dto);
		return new ResponseEntity<>(adrs, HttpStatus.CREATED);
	}
	
	@GetMapping("/")
	public ResponseEntity<List<AddressDTO>> list() {
		List<AddressDTO> list = service.list();
		return new ResponseEntity<>(list, HttpStatus.OK);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<AddressDTO> retrive(@PathVariable Long id) {
	
		AddressDTO adr = service.retrive(id);
		return new ResponseEntity<>(adr,HttpStatus.OK);
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<AddressDTO> update(@RequestBody AddressDTO a, @PathVariable Long id) {
		AddressDTO adr = service.update(a, id);
		return new ResponseEntity<>(adr, HttpStatus.OK);
	}
	
	
	@DeleteMapping("/{id}")
	public ResponseEntity<String> delete(@PathVariable Long id) {
		service.delete(id);
		return new ResponseEntity<>("Address Deleted Successfully!!!",HttpStatus.OK);
	}
	
	@GetMapping("/user/{id}")
	public ResponseEntity addressByUser(@PathVariable Long id) {
		List<AddressDTO> dtos = service.addressByUser(id);
		return new ResponseEntity<>(dtos, HttpStatus.OK);
	}
}
