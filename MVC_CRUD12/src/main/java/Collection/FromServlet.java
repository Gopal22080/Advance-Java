package Collection;

import java.io.IOException;

import Dao.Studentdao;
import Model.StudentModel;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/form")
public class FromServlet extends HttpServlet {

	
	private static final long serialVersionUID = 1L;

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		String name = req.getParameter("name");
		String email = req.getParameter("email");
		String cgpa = req.getParameter("cgpa");
		String age = req.getParameter("age");
		
		StudentModel sm = new StudentModel();
		sm.setName(name);
		sm.setEmail(email);
		sm.setCgpa(cgpa);
		sm.setAge(age);
		
		Studentdao dao = new Studentdao();
		int i = dao.addStudent(sm);
		
		if(i>0) {
			
			req.setAttribute("msg","Student Registartion Successfully");
			req.getRequestDispatcher("index.jsp").forward(req, resp);
		}
	}
}
