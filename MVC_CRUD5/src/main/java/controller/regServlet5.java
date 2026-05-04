package controller;

import java.io.IOException;

import dao.studentDao5;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.student5;

@WebServlet("/crud05")
public class regServlet5 extends HttpServlet{
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

		String name = req.getParameter("name");
		String email = req.getParameter("email");
		String phone = req.getParameter("phone");
		
		student5 st=new student5();
		st.setId(0);
		st.setName(name);
		st.setEmail(email);
		st.setPhone(phone);
		
		
		studentDao5 sd = new studentDao5();
		int i = sd.addStudent5(st);
		
		if(i>0) {
			req.setAttribute("msg", "Sucefully");
			req.getRequestDispatcher("crud5.jsp").forward(req, resp);
		}
		
	}
}
