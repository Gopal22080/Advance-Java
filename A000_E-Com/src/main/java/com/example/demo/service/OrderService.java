package com.example.demo.service;

import java.util.List;

import com.example.demo.dto.OrderDTO;
import com.example.demo.dto.OrderItemDTO;
import com.example.demo.dto.userDTO;

public interface OrderService {

	public OrderDTO create(OrderDTO dto);
	public OrderItemDTO create(OrderItemDTO dto);
	public List<OrderDTO> list(userDTO dto);
	
}
