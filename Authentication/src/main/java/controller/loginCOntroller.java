package controller;

import java.io.IOException;

import dao.UserDao;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.user;


// login check karva mate email and Password ne check kare data base ma che k nahii

//aa login req.jsp ma form ma connect che 
@WebServlet("/login")// 1.1 dairect login par lei jat 
public class loginCOntroller extends HttpServlet {
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	
		//1.2 check kare Data base ma che k nahiii
		String email = req.getParameter("email");
		String pass = req.getParameter("pass");

		//1.3
		user u = new user();
		u.setEmail(email);
		u.setPass(pass);
		
	
		//1.4
		UserDao dao = new UserDao();
	 user exist =	dao.loginCheck(u);// pura deta la k yaha pe return karega
	 						// 1.5aa loginCheck no ek method banav user dao ma
	 
	 
	 if(exist == null) {
		 req.setAttribute("err", "Invalid");
		 req.getRequestDispatcher("index.jsp").forward(req, resp);
		 

	 }
	 
	 else {
		 
		 req.setAttribute("User", exist.getName());// User  k ek attribute ma name lei ne jayy
		 req.getRequestDispatcher("home.jsp").forward(req, resp);

	 }
	}
}
