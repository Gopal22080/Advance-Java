package com;

import java.io.IOException;
import java.util.ArrayList;

import dao.IndexDao;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Index;

@WebServlet("/display")
public class displayController extends HttpServlet{
		@Override
		protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
			
			
			IndexDao ID = new IndexDao();
		//	ArrayList<Index> al=dao.IndexDao();
			ArrayList<Index> al =  ID.viewIndex();
			req.setAttribute("deta", al);
			req.getRequestDispatcher("display.jsp").forward(req, resp);
			
		}
}
