package com.example.demo.service;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.dto.ProductDTO;
import com.example.demo.model.Category;
import com.example.demo.model.Product;
import com.example.demo.paylod.ResourceNotFoundException;
import com.example.demo.repo.CategoryRepo;
import com.example.demo.repo.ProductRepo;

@Service
public class ProductServiceImpl implements ProductService {

	@Autowired
	ProductRepo repo;

	@Autowired
	CategoryRepo categoryRepo;

	@Autowired
	ModelMapper mapper;

	@Override
	public ProductDTO create(ProductDTO product) {
		Product p = mapper.map(product, Product.class);
		Category c = categoryRepo.findById(product.getCategoryId())
				.orElseThrow(() -> new ResourceNotFoundException("Category", "Id", product.getCategoryId()));
	p.setCategory(c);
		Product created = repo.save(p);
		return mapper.map(created, ProductDTO.class);
	}
	@Override
	public List<ProductDTO> list() {
		List<Product> all = repo.findAll();
		List<ProductDTO> dtos = all.stream().map(p -> mapper.map(p, ProductDTO.class)).collect(Collectors.toList());
		return dtos;
	}
	@Override
	public ProductDTO retrive(Long id) {
		Product p = repo.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Product", "Id", id));

		return mapper.map(p, ProductDTO.class);
	}
	@Override
	public ProductDTO update(ProductDTO product, Long id) {
		Product p = repo.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Product", "Id", id));
		p.setName(product.getName());
		p.setPrice(product.getPrice());
		p.setQty(product.getQty());
		p.setImage(product.getImage());
		Category c = categoryRepo.findById(product.getCategoryId())
				.orElseThrow(() -> new ResourceNotFoundException("Category", "Id", product.getCategoryId()));
		p.setCategory(c);
		Product updated = repo.save(p);
		return mapper.map(updated, ProductDTO.class);
	}
	@Override
	public void delete(Long id) {

		Product p = repo.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Product", "Id", id));

		repo.delete(p);

	}
	@Override
	public List<ProductDTO> findByUser(Long userId) {
		List<Product> productss = repo.findByUser_Id(userId);
		return productss.stream().map(p -> mapper.map(p, ProductDTO.class)).collect(Collectors.toList());
	}
	@Override
	public List<ProductDTO> findByCategory(Long categoryId) {
		List<Product> productsss = repo.findByCategoryId(categoryId);
		return productsss.stream().map(p-> 
											mapper.map(p, ProductDTO.class)).
											collect(Collectors.toList());
	}

}