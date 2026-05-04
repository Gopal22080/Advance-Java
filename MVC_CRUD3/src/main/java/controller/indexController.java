package controller;

import java.io.IOException;

import dao.indexDao;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.index;

@WebServlet("/reg")
public class indexController extends HttpServlet {

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	
		String name = req.getParameter("name");
		String email = req.getParameter("email");
		
		index in = new index();
		in.setName(name);
		in.setEmail(email);
		
		indexDao dao = new indexDao();
		int i =dao.addIndex(in);
	
		if(i>0) {
			req.setAttribute("msg", "Registration Successfully");
			req.getRequestDispatcher("index.jsp").forward(req, resp);
		}
	
	}
}
