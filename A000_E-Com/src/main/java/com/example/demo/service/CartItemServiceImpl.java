package com.example.demo.service;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.dto.CartItemsDTO;
import com.example.demo.model.CartItems;
import com.example.demo.repo.CartItemsRepo;

@Service
public class CartItemServiceImpl implements CartItemService{

	@Autowired
	CartItemsRepo crepo;
	
@Autowired
ModelMapper mapper;
	
	@Override
	public CartItemsDTO create(CartItemsDTO dto) {
		
		CartItems citem = mapper.map(dto, CartItems.class);
		CartItems created = crepo.save(citem);
		return mapper.map(created, CartItemsDTO.class);
		
		}

}
