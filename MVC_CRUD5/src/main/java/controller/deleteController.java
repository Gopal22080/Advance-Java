package controller;

import java.io.IOException;

import dao.studentDao5;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/delete")
public class deleteController extends HttpServlet {

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		int id = Integer.parseInt(req.getParameter("sid"));
	
		studentDao5 dao = new studentDao5();
		int i =dao.deleteStudent(id);
		
		if(i>0) {
			req.getRequestDispatcher("display").forward(req, resp);
		}
	}
}
