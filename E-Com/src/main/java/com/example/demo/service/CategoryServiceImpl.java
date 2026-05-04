package com.example.demo.service;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.dto.CategoryDTO;
import com.example.demo.model.Category;
import com.example.demo.paylod.ResourceNotFoundException;
import com.example.demo.repo.CategoryRepo;

@Service
public class CategoryServiceImpl implements CategoryService {

    @Autowired
    CategoryRepo repo;

    @Autowired
    ModelMapper mapper;

    @Override
    public CategoryDTO create(CategoryDTO category) {
        Category cat = mapper.map(category, Category.class);
        Category created = repo.save(cat);
        return mapper.map(created, CategoryDTO.class);
    }

    @Override
    public List<CategoryDTO> list() {
        List<Category> all = repo.findAll();
        List<CategoryDTO> dtos = all.stream()
                .map(c -> mapper.map(c, CategoryDTO.class)).collect(Collectors.toList());
        return dtos;
    }

    @Override
    public CategoryDTO update(CategoryDTO category, Long id) {

        Category c = repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Category", "Id", id));
        c.setName(category.getName());
        Category updated = repo.save(c);
        return mapper.map(updated, CategoryDTO.class);
    }

    @Override
    public void delete(Long id) {

        Category c = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Category", "Id", id));
        repo.delete(c);
    }

    @Override
    public CategoryDTO retrive(Long id) {
        Category c = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Category", "Id", id));
        return mapper.map(c, CategoryDTO.class);
    }

}