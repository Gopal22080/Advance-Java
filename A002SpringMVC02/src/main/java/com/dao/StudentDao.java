package com.dao;

import java.util.List;

import com.model.Student2;
 
public interface StudentDao  {
	public void addorUpdate(Student2 student);
	public List<Student2> allStudent2();
	public Student2 StudentById(int id);
	public void deleteStudent(int id);
	
}
