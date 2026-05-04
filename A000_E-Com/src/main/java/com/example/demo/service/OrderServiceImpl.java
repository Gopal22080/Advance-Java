package com.example.demo.service;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.dto.OrderDTO;
import com.example.demo.dto.OrderItemDTO;
import com.example.demo.dto.userDTO;
import com.example.demo.model.Order;
import com.example.demo.model.OrderItems;
import com.example.demo.model.User;
import com.example.demo.repo.OrderItemRepo;
import com.example.demo.repo.OrderRepo;


@Service
public class OrderServiceImpl implements OrderService {

	
	@Autowired
	OrderRepo repo;
	
	
	@Autowired
	ModelMapper mapper;
	
	@Autowired
	OrderItemRepo itemrepo;
	
	@Override
	public OrderDTO create(OrderDTO dto) {
		// TODO Auto-generated method stub
		
		Order created = repo.save(mapper.map(dto, Order.class));
		
		
		return mapper.map(created, OrderDTO.class);
	}
	@Override
	public OrderItemDTO create(OrderItemDTO dto) {
		// TODO Auto-generated method stub
		OrderItems created = itemrepo.save(mapper.map(dto, OrderItems.class));
		
		return mapper.map(created, OrderItemDTO.class);
	}
	@Override
public List<OrderDTO> list(userDTO dto) {
		
		List<Order> orders = repo.findByUser(mapper.map(dto, User.class));
		List<OrderDTO> items = 
				orders.stream().map(ord->{
					return mapper.map(ord,OrderDTO.class);
				}).collect(Collectors.toList());
				
		return items;
	}

}
