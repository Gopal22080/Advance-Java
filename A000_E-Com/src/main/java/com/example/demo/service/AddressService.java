package com.example.demo.service;

import java.util.List;

import com.example.demo.dto.AddressDTO;

public interface AddressService {
	
	public AddressDTO create(AddressDTO a);
	public List<AddressDTO> list();
	public AddressDTO retrive(Long id);
	public AddressDTO update(AddressDTO a, Long id);
	public void delete(Long id);
	public List<AddressDTO> addressByUser(Long id);
	
	
	
	
}