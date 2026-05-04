package controller;

import java.io.IOException;

import dao.reqDao;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Req;

@WebServlet("/std")
public class Servlet extends HttpServlet{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		String name = req.getParameter("name");
		String email = req.getParameter("email");
		String phone = req.getParameter("phone");
		
		Req re = new Req();
		re.setId(0);
		re.setName(name);
		re.setEmail(email);
		re.setPhone(phone);
		
//		reqDao rd = reqDao();
//		int i = rd.addReq(re);
		

		reqDao rd = new reqDao();
		int i = rd.addReq(re);
		
		if(i>0) {
			req.setAttribute("msg", "Done");
			req.getRequestDispatcher("index.jsp").forward(req, resp);
		}
		
		
	}
}
