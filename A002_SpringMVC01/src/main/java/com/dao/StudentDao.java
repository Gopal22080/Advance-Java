package com.dao;

import java.util.List;

import com.model.Student;

public interface StudentDao {

	
	public void addouUpdateStudent(Student student);
	public List<Student> allStudents();
	public Student studentbyid(int id);
	public void deleteStudent(int id);
	
}
