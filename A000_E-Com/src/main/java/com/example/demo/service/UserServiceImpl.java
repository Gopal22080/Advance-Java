package com.example.demo.service;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.Repository;
import org.springframework.stereotype.Service;

import com.example.demo.dto.userDTO;
import com.example.demo.model.Role;
import com.example.demo.model.User;
import com.example.demo.paylod.ResourceNotFoundException;
import com.example.demo.repo.UserRepo;

@Service
public class UserServiceImpl implements UserService {

	@Autowired
	UserRepo repo;
	
	@Autowired
	ModelMapper mapper;

	@Override
	public userDTO create(userDTO user) {
		User users = mapper.map(user, User.class);
		User createdUser = repo.save(users);
		return mapper.map(createdUser, userDTO.class);
	}

	@Override
	public List<userDTO> list() {
		
		List<User> all = repo.findAll();
		List<userDTO> dtos = all.stream().map(u->
		{return mapper.map(u, userDTO.class);
				}).collect(Collectors.toList());
		return dtos;
	}

	@Override
	public userDTO update(userDTO user, Long id) {

		User u = repo.findById(id).orElseThrow(()->new ResourceNotFoundException("User", "Id", id));
		u.setName(user.getName());
		u.setEmail(user.getEmail());
		u.setPassword(user.getPassword());
		u.setRole(mapper.map(user.getRole(), Role.class));
		
		return mapper.map(repo.save(u), userDTO.class);
	}
	
	@Override
	public userDTO retrive(Long id) {
		
		User u = repo.findById(id).orElseThrow(()-> new ResourceNotFoundException("User", "Id", id));
		return mapper.map(u, userDTO.class);
	}
	
	@Override
	public void delete(Long id) {
		
		User u = repo.findById(id).orElseThrow(()-> new ResourceNotFoundException("User", "Id", id));
		repo.delete(u);
	}

	@Override
	public List<userDTO> findByRole(Long roleId) { //4 Service kya karega- Repository ko bolegi database se data laao

	   List<User> users = repo.findByRoleId(roleId);
	   List<userDTO> dtos = users.stream()
	            .map(user -> mapper.map(user, userDTO.class))
	            .collect(Collectors.toList());
	    return dtos;
	}
}


