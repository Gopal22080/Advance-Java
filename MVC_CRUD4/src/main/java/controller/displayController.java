package controller;

import java.io.IOException;
import java.util.ArrayList;

import dao.studentdao4;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.student4;
@WebServlet("/display")
public class displayController extends HttpServlet {


	private static final long serialVersionUID = 1L;

	
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		//ArrayList<student4> al = dao.ViewStudent();
		studentdao4 sd = new studentdao4();
		ArrayList<student4> al =  sd.ViewStudent();
		req.setAttribute("deta", al);
	req.getRequestDispatcher("Display.jsp").forward(req, resp);
	}
}
