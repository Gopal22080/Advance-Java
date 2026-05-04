package Collection;

import java.io.IOException;
import java.util.ArrayList;

import Dao.Studentdao;
import Model.StudentModel;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class displayServlet extends HttpServlet{

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	
		
		Studentdao dao = new Studentdao();
		ArrayList<StudentModel> al = dao.viewStudent();
		
		req.setAttribute("", al);
	}
	
}
