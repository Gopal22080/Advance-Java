package com;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/search")
public class searchServlet extends HttpServlet {

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	
	String q= req.getParameter("q");
	PrintWriter pw = resp.getWriter();
	String data = "";
	
	
	try {
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection cn = DriverManager.getConnection("jdbc:mysql://localhost:3306/28aug_2025_java","root","B8214368");
		
		Statement st = cn.createStatement();
		
		data+="<ul>";
		ResultSet rs= st.executeQuery("select * from product where (id,name,email) like '"+q+"%'");
		while(rs.next()) {
			data+="<li>";
			data +="ID :"+ rs.getInt("id");
			data += "Name :" +rs.getString("name");
			data+= "Email :" +rs.getString("email");
			data+="</li>";
		}
		
		data+="</ul>";
		
	} catch (ClassNotFoundException | SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	pw.append(data);
	}
	
	
}
