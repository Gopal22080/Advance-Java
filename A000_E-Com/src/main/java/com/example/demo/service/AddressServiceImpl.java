package com.example.demo.service;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.dto.AddressDTO;
import com.example.demo.model.Address;
import com.example.demo.model.User;
import com.example.demo.paylod.ResourceNotFoundException;
import com.example.demo.repo.AddressRepo;
import com.example.demo.repo.UserRepo;


@Service
public class AddressServiceImpl implements AddressService {

	@Autowired
	ModelMapper mapper;
	
	@Autowired
	AddressRepo repo;
	
	@Autowired
	UserRepo urepo;
	
	@Override
	public AddressDTO create(AddressDTO a) {
		// TODO Auto-generated method stub
			Address adr = mapper.map(a,Address.class);
			Address adrs = repo.save(adr);
		return mapper.map(adrs, AddressDTO.class);
	}

	@Override
	public List<AddressDTO> list() {
		// TODO Auto-generated method stub
		List<Address> list = repo.findAll();
		return list.stream().map(a-> mapper.map(a, AddressDTO.class)).toList();
	}

	@Override
	public AddressDTO retrive(Long id) {
		Address a = repo.findById(id).orElseThrow(()-> new ResourceNotFoundException("Address","Id",id));
		return mapper.map(a, AddressDTO.class);
	}

	@Override
	public AddressDTO update(AddressDTO a, Long id) {
		Address ad = repo.findById(id).orElseThrow(()-> new ResourceNotFoundException("Address", "Id", id));
		
		ad.setAddressLine(a.getAddressLine());
		ad.setCity(a.getCity());
		ad.setCountry(a.getCountry());
		ad.setPincode(a.getPincode());
		ad.setState(a.getState());
		Address updated = repo.save(ad);
		return mapper.map(updated, AddressDTO.class);
		
	}

	@Override
	public void delete(Long id) {

	Address ad = repo.findById(id).orElseThrow(()-> new ResourceNotFoundException("Address", "Id", id));
	 repo.delete(ad);
	}

	@Override
	public List<AddressDTO> addressByUser(Long id) {
		
		User user = urepo.findById(id).orElseThrow(()-> new ResourceNotFoundException("User", "Id", id));
		List<Address> alist = repo.findByUser(user);
		List<AddressDTO> dtos = alist.stream().map(d->{
			return mapper.map(d, AddressDTO.class);
		}).collect(Collectors.toList());
		return dtos;
		
//		return list.stream().map(ad-> mapper.map(ad, AddressDTO.class)).toList();
	}

}
