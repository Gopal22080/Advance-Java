package com;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/chain")
public class IndexServlet extends HttpServlet {
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	String name = req.getParameter("name");
	String email = req.getParameter("email");
	
	
	PrintWriter pw= resp.getWriter();
	pw.write("<h1>Registration success</h1>");
	//pw.write=HTML code lakhva mate
	
	
	req.getRequestDispatcher("Demo").forward(req, resp);
	//getRequestDispatcher =server ne kahe che: “aa JSP file laav
	
	
//	req.setAttribute("user",name);
	//req.getRequestDispatcher("chain01.jsp").include(req, resp);
	
	
	//req.getRequestDispatcher("Demo").forward(req, resp);
//	resp.sendRedirect("chain01.jsp");
	
	}
	
}
