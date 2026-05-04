package com.example.demo.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.StudentModel;
import com.example.demo.paylod.ResourceNotFoundException;
import com.example.demo.repo.StudentRepo;
import com.example.demo.service.StudentService;

@Service
public class ServiceIMPL implements StudentService {

	@Autowired
	private StudentRepo repo;

	@Override
	public StudentModel create(StudentModel st) {
		return repo.save(st);
	}

	@Override
	public List<StudentModel> read() {
		return repo.findAll();
	}

	@Override
	public StudentModel retrive(int id) {
		return repo.findById(id).orElseThrow(()->new ResourceNotFoundException("Student", "ID", id));
	}

	@Override
	public StudentModel update(StudentModel st, int id) {
		StudentModel std = repo.findById(id).orElseThrow();
		std.setName(st.getName());
		std.setEmail(st.getEmail());
		return repo.save(std);
	}

	@Override
	public void destroy(int id) {
		repo.deleteById(id);
	}
}
