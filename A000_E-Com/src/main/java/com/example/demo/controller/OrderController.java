package com.example.demo.controller;

import java.util.List;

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

import com.example.demo.dto.AddressDTO;
import com.example.demo.dto.CartDTO;
import com.example.demo.dto.CartItemDTOview;
import com.example.demo.dto.CartItemsDTO;
import com.example.demo.dto.OrderDTO;
import com.example.demo.dto.OrderItemDTO;
import com.example.demo.dto.userDTO;
import com.example.demo.model.Address;
import com.example.demo.model.Cart;
import com.example.demo.model.User;
import com.example.demo.service.AddressService;
import com.example.demo.service.CartService;
import com.example.demo.service.OrderService;
import com.example.demo.service.UserService;

@RestController
@RequestMapping("/orders")
public class OrderController {

	@Autowired
	AddressService aservice;
	
	@Autowired
	UserService uservice;
	
	@Autowired
	OrderService oservice;
	
	@Autowired
	CartService cservice;
	
	@Autowired
	ModelMapper mapper;
	
	@PostMapping("/")
	public void create(@RequestBody OrderDTO dto, @RequestParam("address") Long aid) {
				AddressDTO  address = aservice.retrive(aid);
				userDTO user = uservice.retrive(2l);
				dto.setUser(user);
				dto.setAddress(address);
				
				OrderDTO createdOrder =  oservice.create(dto);
			 CartDTO cart =	cservice.cartByUser(mapper.map(user, User.class));
			
			 OrderItemDTO odto = new OrderItemDTO();
			 for(CartItemDTOview cartitem: cart.getItems() ) {
				 odto.setOrder(createdOrder);
				 odto.setProduct(cartitem.getProduct());
				 odto.setQty(cartitem.getQty());
				 odto.setPrice(cartitem.getProduct().getPrice());
				 oservice.create(odto);
				 
			 }
		}
	
	
	@GetMapping("/")
	public ResponseEntity<List<OrderDTO>> list()
	{
		userDTO dto = uservice.retrive(2l);
		List<OrderDTO> all =  oservice.list(dto);
		
		return new ResponseEntity<>(all,HttpStatus.OK);
	}
}
