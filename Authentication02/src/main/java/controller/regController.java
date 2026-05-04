package controller;

import java.io.IOException;

import dao.userDao;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.userJava;

@WebServlet("/reg")
public class regController extends HttpServlet{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	//deta Get karva mate 
		String Name = req.getParameter("Name");
		String email = req.getParameter("email");
		String pass = req.getParameter("pass");
		String gender =  req.getParameter("gender");
		// aahiya String ne je Option ma array ma click thatu eene String ma Convert Kairu
		String[] lang=req.getParameterValues("lang");
				//lang nam ka aaray ban gaya[]
		String country = req.getParameter("country");
		String address = req.getParameter("address");
		
		String lng = " ";
		for(String l : lang) {
			lng=lng+l+",";
		}
		
		userJava user = new userJava();
		user.setName(Name);
		user.setEmail(email);
		user.setPass(pass);
		user.setGender(gender);
		user.setLang(lng);
		user.setCountry(country);
		user.setAddress(address);
		
		// dao ma add UserBanav
		userDao dao = new userDao();
		

		if(dao.isEmailExist(email)) {

			req.setAttribute("err", "Email Already Exists???");
			req.getRequestDispatcher("reg.jsp").forward(req, resp);

		}
		
		else {		
			int i = dao.addUser(user);
			if(i>0) {
				req.setAttribute("msg", "Register SuccessFully!!!");
				req.getRequestDispatcher("reg.jsp").forward(req, resp);
			}
		
		}
		
	}
}
