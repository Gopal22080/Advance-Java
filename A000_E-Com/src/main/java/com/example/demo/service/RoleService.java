package com.example.demo.service;

import java.util.List;

import com.example.demo.dto.RoleDTO;

public interface RoleService {

	public RoleDTO create(RoleDTO dto);
	public List<RoleDTO> list();
	public RoleDTO retrive(Long id);
	public RoleDTO update(RoleDTO dto, Long id);
	public void delete(Long id);	
	
	
}
