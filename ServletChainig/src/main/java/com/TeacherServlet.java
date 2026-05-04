package com;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/chain02")
public class TeacherServlet extends HttpServlet{

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String name = req.getParameter("name");
		String RollNumber = req.getParameter("number");
		
		PrintWriter pw = resp.getWriter();
		pw.write("<h1>Teacher Calling!!!</h1>");
		
		req.getRequestDispatcher("chain02.jsp").forward(req,resp);
		
		
		
	}

}
