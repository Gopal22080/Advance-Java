package controller;

import java.io.IOException;

import dao.studentdao;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Student;
@WebServlet("/index")
public class regServlet2 extends HttpServlet {
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	
		String name=req.getParameter("name");
		String email = req.getParameter("email");
		String phone = req.getParameter("phone");
				
		Student st = new Student(); 
		st.setName(name);
		st.setEmail(email);
		st.setPhone(phone);
		
		studentdao dao = new studentdao();
		int i = dao.addStudent(st);
		
		if (i>0){
			req.setAttribute("msg","Successfully");
			req.getRequestDispatcher("index.jsp").forward(req, resp);
		}
	}
}
