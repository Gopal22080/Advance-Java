package controller;

import java.io.IOException;

import dao.studentdao;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/delete")
public class deleteController extends HttpServlet{
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	
		//String id = req.getParameter("sid");// eene Int ma COnvert KAr
		int id = Integer.parseInt(req.getParameter("sid"));
		
		studentdao dao = new studentdao();
		int i = dao.deleteStudent(id);
		if(i>0) {
			req.getRequestDispatcher("display").forward(req, resp);
		}
	}
}
