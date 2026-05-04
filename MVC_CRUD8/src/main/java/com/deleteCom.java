package com;

import java.io.IOException;

import dao.IndexDao;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/delete")
public class deleteCom extends HttpServlet{
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	
		int id = Integer.parseInt(req.getParameter("sid"));
	
		IndexDao ID = new IndexDao();
		 int i = ID.deleteIndex(id);
		 
		 if(i>0) {
			 req.getRequestDispatcher("display").forward(req, resp);
		 }
		 
	}
}
