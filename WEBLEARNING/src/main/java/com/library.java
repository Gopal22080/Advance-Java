package com;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/lib")
public class library extends HttpServlet {

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		//System.out.println("Calling library....");
		
		//req cycle
		String name = req.getParameter("name");
		String qty = req.getParameter("qty");
		
		
		try {
			Class.forName("com.mysql.jdbc.Driver");
			Connection cn = DriverManager.getConnection("jdbc:mysql://localhost:3306/28aug_2025_java","root","B8214368");
			
			
			PreparedStatement ps = cn.prepareStatement("insert into library value (?,?,?)");
			ps.setInt(1, 0);
			ps.setString(2, "name");
			ps.setString(3, "qty");
			
			int i  = ps.executeUpdate();
			
			if(i>0) {
				//System.out.println("done");
				req.setAttribute("msg", "Registration Success!!");
				req.getRequestDispatcher("library.jsp").forward(req, resp);
				
			}
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
	}
}
