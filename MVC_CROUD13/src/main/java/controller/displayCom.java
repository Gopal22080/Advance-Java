package controller;

import java.io.IOException;
import java.util.ArrayList;

import dao.studentdao;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.student;
@WebServlet("/display")
public class displayCom extends HttpServlet {

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		studentdao dao = new studentdao();
	
		ArrayList<student> al = dao.viewStudent();
	req.setAttribute("deta", al);
	
		req.getRequestDispatcher("display.jsp").forward(req, resp);
	
	
	}
	
}
