package controller;

import java.io.IOException;

import dao.IndexDao;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Index;

@WebServlet("/Index")
public class IndexServlet extends HttpServlet{

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	
		String name = req.getParameter("name");
		String email = req.getParameter("email");
		String phone = req.getParameter("phone");
			
		Index in = new Index();
		in.setId(0);
		in.setName(name);
		in.setEmail(email);
		in.setPhone(phone);
	
		
		
		IndexDao dao = new IndexDao();
		int i = dao.addIndex(in);
		
		//i=0;
		if(i>0) {
			req.setAttribute("msg", "SuccessFully");
			req.getRequestDispatcher("Index.jsp").forward(req, resp);
		}
	}
}
