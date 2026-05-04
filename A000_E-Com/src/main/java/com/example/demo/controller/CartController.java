package com.example.demo.controller;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.CartDTO;
import com.example.demo.dto.CartItemsDTO;
import com.example.demo.dto.userDTO;
import com.example.demo.model.User;
import com.example.demo.service.CartItemService;
import com.example.demo.service.CartItemServiceImpl;
import com.example.demo.service.CartService;
import com.example.demo.service.ProductService;
import com.example.demo.service.UserService;

@RestController
@RequestMapping("cart")
public class CartController {

	@Autowired
	CartService cservice;

	@Autowired
	UserService uservice;

	@Autowired
	ModelMapper mapper;

	@Autowired
	ProductService pservice;

	@Autowired
	CartItemService citemService;

	
	@PreAuthorize("hasRole('USER')")
	@PostMapping("/")
	public ResponseEntity<CartItemsDTO> create(@RequestBody CartItemsDTO dto, @RequestParam("product") Long id) {

		dto.setProduct(pservice.retrive(id));
		userDTO udto = uservice.retrive(2l);

		CartDTO isExist = cservice.cartByUser(mapper.map(udto, User.class));
		if (isExist == null) {
			CartDTO cd = new CartDTO();
			cd.setUser(udto);
			isExist = cservice.create(cd);

		}
		dto.setCart(isExist);
		CartItemsDTO created = citemService.create(dto);
		return new ResponseEntity<>(created, HttpStatus.CREATED);

	}
	
	@GetMapping("/")
	public ResponseEntity<CartDTO> retrive() {
		userDTO udto = uservice.retrive(2l);
		CartDTO c =  cservice.cartByUser(mapper.map(udto, User.class));
		return new ResponseEntity<>(c, HttpStatus.OK);
		
	}
}
