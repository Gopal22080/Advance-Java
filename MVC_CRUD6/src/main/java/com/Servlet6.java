package com;

import java.io.IOException;

import dao.StudentDao;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.student6;

@WebServlet("/reg")
public class Servlet6 extends HttpServlet{

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		String name = req.getParameter("name");
		String age = req.getParameter("age");
	
		
		student6 st = new student6();
		//st.setId(0);
		st.setName(name);
		st.setAge(age);
		
		StudentDao sd = new StudentDao();
		int i = sd.addStudent(st);
		
		if(i>0) {
			req.setAttribute("msg", "Done");
			req.getRequestDispatcher("form.jsp").forward(req, resp);
		}
	}
	
	
	
}
