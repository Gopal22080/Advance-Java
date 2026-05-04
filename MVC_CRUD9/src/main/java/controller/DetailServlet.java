package controller;

import java.io.IOException;

import dao.DetailDao;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.ModelDetail;

@WebServlet("/detail")
public class DetailServlet extends HttpServlet {

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

	String name = req.getParameter("name");
	String email = req.getParameter("email");
	String phone = req.getParameter("phone");
	
	ModelDetail md = new ModelDetail();
	//md.setId(0);
	md.setName(name);
	md.setEmail(email);
	md.setPhone(phone);
	
	DetailDao dd = new DetailDao();
	int i = dd.addDetail(md);
	
	if(i>0) {
		req.setAttribute("msg","Done");
		req.getRequestDispatcher("display.jsp").forward(req, resp);
	}
	
	}
}
