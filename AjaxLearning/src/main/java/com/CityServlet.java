package com;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.sun.net.httpserver.Request;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/cities")
public class CityServlet extends HttpServlet{

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	int ctid = Integer.parseInt(req.getParameter("ctid"));
	PrintWriter pw = resp.getWriter();	
	
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
		Connection cn = DriverManager.getConnection("jdbc:mysql://localhost:3306/28aug_2025_java","root","B8214368");
		
		
		PreparedStatement ps = cn.prepareStatement("select * from city where state_id=?");
		ps.setInt(1, ctid);
		
		ResultSet rs = ps.executeQuery();
		
		String options = "<option>-------Select City----------</option>";
		while(rs.next()) {
			options+="<option this.value='"+rs.getInt(1)+"'>"+rs.getString(2)+"</option>";
		
		}	
		
		pw.append(options);
		
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	
	}
}
