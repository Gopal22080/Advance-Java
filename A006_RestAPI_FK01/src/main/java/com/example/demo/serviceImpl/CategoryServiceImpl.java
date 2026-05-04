package com.example.demo.serviceImpl;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.Category;
import com.example.demo.repo.CategoryRepo;
import com.example.demo.repo.ProductRepo;
import com.example.demo.service.CategoryService;

@Service
//"Spring is class ka object bana ke ready rakho"/
//Ye class business logic wali service class hai, iska object automatically bana do."
public class CategoryServiceImpl implements CategoryService {

    private final ProductRepo productRepo;

	@Autowired
//= "Spring mujhe us object ka use karne do"
	CategoryRepo crepo;

    CategoryServiceImpl(ProductRepo productRepo) {
        this.productRepo = productRepo;
    }

	@Override
	public Category create(Category c) {
		// TODO Auto-generated method stub
		return crepo.save(c);
	}

	@Override
	public List<Category> list() {
		// TODO Auto-generated method stub
		return crepo.findAll();
	}

	@Override
	public Category retrive(int cid) {
		// TODO Auto-generated method stub
			return crepo.findById(cid).orElseThrow(()-> new paylod.ResourceNotFoundException("Category", "ID",cid));
	}

	@Override
	public Category update(Category c, int id) {
		Category cd= crepo.findById(id).orElseThrow(()-> new paylod.ResourceNotFoundException("Category", "ID", id));
		cd.setName(c.getName());
		return crepo.save(cd);
	}
	@Override
	public void destroy(int id) {
		Category cd= crepo.findById(id).orElseThrow(()-> new paylod.ResourceNotFoundException("Category", "ID", id));
		crepo.delete(cd);
		
	}
}
