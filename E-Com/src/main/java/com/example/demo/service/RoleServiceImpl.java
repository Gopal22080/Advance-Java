package com.example.demo.service;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.dto.RoleDTO;
import com.example.demo.model.Role;
import com.example.demo.paylod.ResourceNotFoundException;
import com.example.demo.repo.RoleRepo;

@Service
public class RoleServiceImpl implements RoleService {

	@Autowired
	RoleRepo repo;
	
	@Autowired 
	ModelMapper mapper;
	
	@Override
	public RoleDTO create(RoleDTO dto) {//Pahele Create kiya and RoleDTo ka dto object banaya
		Role role = mapper.map(dto, Role.class);//fir Dto ko mapper class k throw Role Entity me convert kiya and uska object banaya "role"                                                                   
		Role created =repo.save(role);//Role DTO ko role me convert kar ke save kiya and iska object banaya created
		return mapper.map(created, RoleDTO.class);// us created ko le k fir se mapper class k throu created jo role me tha usko RoleDto me convert kiya
	}

	@Override
	public List<RoleDTO> list() {
		List<Role> roles = repo.findAll();
		List<RoleDTO> dtos= roles.stream().map(role->{ return mapper.map(role, RoleDTO.class);
		}).collect(Collectors.toList()); 
		return dtos;
	}

	@Override
	public RoleDTO retrive(Long id) {
	Role role=	repo.findById(id).orElseThrow(()->new ResourceNotFoundException("Role", "ID", id));
		return mapper.map(role, RoleDTO.class);
	}

	@Override
	public RoleDTO update(RoleDTO dto, Long id) {
	Role role=	repo.findById(id).orElseThrow(()->new ResourceNotFoundException("Role", "ID", id));
	role.setName(dto.getName());
	role.setCreatedAt(dto.getCreatedAt());	
		return mapper.map(repo.save(role),RoleDTO.class);
	}

	@Override
	public void delete(Long id) {
	Role role=	repo.findById(id).orElseThrow(()->new ResourceNotFoundException("Role", "ID", id));	
	repo.delete(role);
	}



}
