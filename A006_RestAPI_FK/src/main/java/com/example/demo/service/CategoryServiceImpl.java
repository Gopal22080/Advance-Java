package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Repo.CategoryRepo;
import com.example.demo.model.Categorys;
import com.example.demo.paylod.ResourceNotFoundException;

@Service
public class CategoryServiceImpl implements CategoryService {
	@Autowired
	CategoryRepo cat;

	@Override
	public Categorys create(Categorys c) {
		// TODO Auto-generated method stub
		return cat.save(c);
	}

	@Override
	public List<Categorys> list() {
		// TODO Auto-generated method stub
		return cat.findAll();
	}

	@Override
	public Categorys retrieve(int cid) {
		// TODO Auto-generated method stub
		return cat.findById(cid).orElseThrow(() -> new ResourceNotFoundException("Catetgory", "id9", cid));
	}

	@Override
	public Categorys update(Categorys c, int id) {
		Categorys cd = cat.findById(id).orElseThrow(() -> new ResourceNotFoundException("Catetgory", "id9", id));
		cd.setName(c.getName());
		return cat.save(cd);

	}

	@Override
	public void destroy(int id) {
		Categorys cd = cat.findById(id).orElseThrow(() -> new ResourceNotFoundException("Catetgory", "id9", id));
		cat.deleteById(id);
	}

}
