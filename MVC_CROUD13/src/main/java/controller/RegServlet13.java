package controller;

import java.io.IOException;

import dao.studentdao;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.student;

@WebServlet("/web")
public class RegServlet13 extends HttpServlet{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		String name = req.getParameter("name");
		String email = req.getParameter("email");
		String phone = req.getParameter("phone");
		
		student st = new student();
		st.setId(0);
		st.setName(name);
		st.setEmail(email);
		st.setPhone(phone);
		
		
		studentdao sd = new studentdao();
		
		
		int i = sd.addStudent2(st);
	
		if(i>0) {
			req.setAttribute("msg", "sucesfully");
 			req.getRequestDispatcher("web.jsp").forward(req, resp);
		}
	}

}
