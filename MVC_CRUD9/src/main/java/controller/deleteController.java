package controller;

import java.io.IOException;

import dao.DetailDao;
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
		
		DetailDao dd = new DetailDao();
		int i = dd.deleteDetail(id);
		
		if(i>0) {
			req.getRequestDispatcher("display1").forward(req, resp);
		}
	}
}
