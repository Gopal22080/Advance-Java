package com.example.demo.service;

import java.util.List;

import com.example.demo.dto.userDTO;
import com.example.demo.model.Role;

public interface UserService {

	public userDTO create(userDTO user);
	public List<userDTO> list();
	public userDTO retrive(Long id);
	public userDTO update(userDTO user, Long id);
	public void delete(Long id);
	List<userDTO> findByRole(Long roleId);
	
	
}
