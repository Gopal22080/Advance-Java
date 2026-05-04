package com.example.demo.service;

import java.util.List;

import com.example.demo.model.StudentModel;

public interface StudentService {

	public StudentModel create(StudentModel st);
	public List<StudentModel> read();
	public StudentModel retrive(int id);
	public StudentModel update(StudentModel st, int id);
	public  void destroy(int id);
	
}
