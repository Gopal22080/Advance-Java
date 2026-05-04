package com.example.demo.service;

import org.apache.catalina.mapper.Mapper;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.dto.CartDTO;
import com.example.demo.model.Cart;
import com.example.demo.model.User;
import com.example.demo.repo.cartRepo;

@Service
public class CartServiceImpl implements CartService{

	@Autowired
	cartRepo crepo;
	
	@Autowired
	ModelMapper mapper;
	
	
	@Override
	public CartDTO create(CartDTO dto) {

		Cart c = mapper.map(dto, Cart.class ); 
		return mapper.map(crepo.save(c), CartDTO.class );
	}

	@Override
	public CartDTO cartByUser(User user) {
		
		CartDTO dt = null;
		Cart c = crepo.findByUser(user);
		if(c!=null ) {
			dt= mapper.map(c, CartDTO.class);
		}
		
		// TODO Auto-generated method stub
		return dt;
	}

	@Override
	public void delete(Long id) {
		// TODO Auto-generated method stub
		
	}

	
}
