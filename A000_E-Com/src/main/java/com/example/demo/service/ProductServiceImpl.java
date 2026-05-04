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
	public ProductDTO update(ProductDTO dto, Long pid) {
		Product p = repo.findById(pid).orElseThrow(() -> new ResourceNotFoundException("Product", "Id", pid));
		p.setName(dto.getName());
		p.setPrice(dto.getPrice());
		p.setStockqty(dto.getStockqty());
		p.setImage(dto.getImage());
		
		Product updated = repo.save(p);
		return mapper.map(updated, ProductDTO.class);
	}
	@Override
	public void delete(Long id) {

		Product p = repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Product", "Id", id));

		repo.delete(p);
	}
	
//	@Override
//	public List<ProductDTO> findByCategory(Long categoryId) {
//		List<Product> products = repo.findByCategoryId(categoryId);
//		return products.stream().map(p->mapper.map(p, ProductDTO.class)).collect(Collectors.toList()); 
//											
//	}
	
//	@Override
//	public List<ProductDTO> findByUser(Long userId) {
//		// TODO Auto-generated method stub
//		return null;
//	}

}