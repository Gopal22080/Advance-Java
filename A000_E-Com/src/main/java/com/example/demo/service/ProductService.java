package com.example.demo.service;

import java.util.List;

import com.example.demo.dto.ProductDTO;

public interface ProductService {

	public ProductDTO create(ProductDTO dto);
	public List<ProductDTO> list();
	public ProductDTO retrive(Long id);
	public ProductDTO update(ProductDTO dto, Long id);
	public void delete(Long id);

	
	
//	public List<ProductDTO> findByUser(Long userId);
//	public List<ProductDTO> findByCategory(Long categoryId);
	
}