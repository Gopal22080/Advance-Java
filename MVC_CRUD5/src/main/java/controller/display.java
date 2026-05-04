package controller;

import java.io.IOException;
import java.util.ArrayList;

import dao.studentDao5;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.student5;

@WebServlet("/display")
public class display extends HttpServlet{

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
				
		studentDao5 sd = new studentDao5();
		sd.viewStudent();
		ArrayList<student5> al1 = sd.viewStudent();
		
		req.setAttribute("deta", al1);
		req.getRequestDispatcher("display.jsp").forward(req, resp);
		
	}
	
	
	
}
