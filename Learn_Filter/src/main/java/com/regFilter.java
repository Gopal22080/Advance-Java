package com;

import java.io.IOException;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebFilter("/reg")
public class regFilter extends HttpFilter implements Filter {

	@Override
	protected void doFilter(HttpServletRequest request, HttpServletResponse response, FilterChain chain)
			throws IOException, ServletException {
	
	
		String name = request.getParameter("name");// Form se Data uthata he
		String email = request.getParameter("email");
		String phone = request.getParameter("phone");
		
		RequestDispatcher rd = request.getRequestDispatcher("reg.jsp");//jsp
		
		
		//Yeh if condition form validation ke liye use hoti hai.
		//Iska purpose yeh check karna hota hai ki user ne name field me kuch enter kiya hai ya nahi.
		if (name.equals("") || name.equals(null)) {// etle Kai nii hoy em jem ka 
			/*
			  name.equals("")
Yeh condition check karti hai ki name empty string hai ya nahi.
Agar user ne input field khaali chhodi ho, to name ki value "" hoti hai.
Is case me condition true ho jaati hai......
	
	name.equals(null)
Yeh condition check karne ki koshish karti hai ki name null hai ya nahi.
Lekin yeh galat tarika hai.
Agar name null ho, to equals() method call karne par NullPointerException aa jaata hai.

|| (Logical OR Operator)
OR operator tab true hota hai jab koi ek condition true ho.
Iska matlab: agar name empty ho ya null ho, to if block execute hoga.

			 */
			
			
			//Error Massage Print Kare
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
		chain.doFilter(request, response);
		
		//chain.doFilter(request, response);
		//ka use Filter me request ko next resource (next filter ya servlet) ke paas bhejne ke liye kiya jaata hai.
	}
}
