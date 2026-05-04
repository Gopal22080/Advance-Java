package com.example.demo.service;

import java.util.List;

import com.example.demo.dto.CategoryDTO;

public interface CategoryService {

	public CategoryDTO create(CategoryDTO c);
	public List<CategoryDTO> list();
	public CategoryDTO retrive(Long id);
	public CategoryDTO update(CategoryDTO c, Long id);
	public void delete(Long id);
	
}
