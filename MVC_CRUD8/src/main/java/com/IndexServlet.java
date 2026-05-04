package com;

import java.io.IOException;

import dao.IndexDao;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Index;

@WebServlet("/index")
public class IndexServlet extends HttpServlet{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String name = req.getParameter("name");
		String email = req.getParameter("email");
		String phone = req.getParameter("phone");
		
		//Index in = new Index();
		Index in = new Index();
		in.setName(name);
		in.setEmail(email);
		in.setPhone(phone);
		
		IndexDao ID= new IndexDao();
		
		int i = ID.addIndex(in);
		
		if(i>0) {
			req.setAttribute("msg", "Done");
			req.getRequestDispatcher("Index.jsp").forward(req, resp);
		}
		
	}
}
