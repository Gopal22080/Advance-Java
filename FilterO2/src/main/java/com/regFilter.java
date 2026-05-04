package com;

import java.io.IOException;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpFilter;

@WebFilter("/reg")
public class regFilter extends HttpFilter  {
	
	@Override
	public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
	throws IOException, ServletException {
	
		//form / reg.jsp se Data Uthata heeeee
		String name = request.getParameter("name");
		String email= request.getParameter("email");
		String phone= request.getParameter("phone");
		
		RequestDispatcher rd = request.getRequestDispatcher("reg.jsp");
		
		
		if (name.equals("") || name.equals(null)) {
			request.setAttribute("nameErr", "Name Required!!!");
			rd.forward(request, response);
		}
		
		if (email.equals("") || email.equals(null)) {
			request.setAttribute("emailErr", "Email Required!!!");
			rd.forward(request, response);
		}
		
		if (phone.equals("") || phone.equals(null)) {
			request.setAttribute("phoneErr", "Phone Required!!!");
			rd.forward(request, response);
		}
		
	
		chain.doFilter(request, response);// aa aanu kam kari ley and Bijja resource ne Forward Kare
		
	}
	
	
}
