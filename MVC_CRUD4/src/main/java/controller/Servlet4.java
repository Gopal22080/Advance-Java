package controller;

import java.io.IOException;

import dao.studentdao4;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.student4;

@WebServlet("/website")
public class Servlet4 extends HttpServlet{

	private static final long serialVersionUID = 1L;

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		
		String name = req.getParameter("name");
		String age = req.getParameter("age");
		
		student4 st = new student4();
	
		st.setName(name);
		st.setAge(age);
		
		studentdao4 sd = new studentdao4();
		int i = sd.addStudentDetail(st);
		
		if(i>0) {
			req.setAttribute("msg","Student detail done");
			req.getRequestDispatcher("Index4.jsp").forward(req, resp);
		}
		
		
	}
}
