package controller;

import java.io.IOException;

import dao.studentdao4;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/delete")
public class deleteCOntroller extends HttpServlet {

	
	private static final long serialVersionUID = 1L;

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	
//		String id = req.getParameter("sid");   //JSP se jo bhii deta aata he ooh String me 
		// aara he isiliye hame usee Integer mee convert karna padta heeee....
		int id = Integer.parseInt(req.getParameter("sid"));

    
		studentdao4 dao = new studentdao4();
		int i = dao.deleteStudent(id);
    	if(i>0) {
    		req.getRequestDispatcher("display").forward(req, resp);
    	}
	}
}
