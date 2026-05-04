package controller;

import java.io.IOException;
import java.util.ArrayList;

import com.sun.net.httpserver.Request;

import dao.indexDao;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.index;

@WebServlet("/display")
public class display extends HttpServlet{
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	indexDao dao = new indexDao(); 
	ArrayList<index> al = dao.viewIndex();
	
	req.setAttribute("deta", al);
	req.getRequestDispatcher("display.jsp").forward(req, resp);
	
	}
}
