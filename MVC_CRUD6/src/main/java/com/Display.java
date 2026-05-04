package com;

import java.io.IOException;
import java.util.ArrayList;

import dao.StudentDao;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.student6;

@WebServlet("/display")
public class Display extends HttpServlet{

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		StudentDao sd = new StudentDao();
	ArrayList<student6> al = sd.viewStudent();
	req.setAttribute("deta", al);
		req.getRequestDispatcher("display.jsp").forward(req, resp);
		
	
	}
}
