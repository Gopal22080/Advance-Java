package com;

import java.io.IOException;

import dao.productdao;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.product;

@WebServlet("/product")
public class Servlet_1 extends HttpServlet{

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	
		String name = req.getParameter("name");
		String email = req.getParameter("email");
		
		System.out.println(name);
		System.out.println(email);
		
		
		// Create Object
		product p = new product();
		
		p.setName(name);
		p.setEmail(email);
		
		productdao dao = new productdao();
		int i =dao.addProduct(p);
		
		if(i>0) {
			req.setAttribute("msg","Successfully");
			req.getRequestDispatcher("product.jsp").forward(req, resp);
		}
		
		
	}
}
