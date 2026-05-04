package controller;

import java.io.IOException;

import org.apache.catalina.User;

import dao.UserDao;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.user;
@WebServlet("/reg")
public class regController extends HttpServlet{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

		//1
		String Name = req.getParameter("Name");
		String email = req.getParameter("email");
		String pass = req.getParameter("pass");
		String gender = req.getParameter("gender");
		String[] lang=req.getParameterValues("lang");
		String country = req.getParameter("country");
		String address = req.getParameter("address");

		
		
		//4
		String lng ="";
		for(String l : lang) {
			lng = lng+l+",";
		}
		
		//2
		// aane model ma set kar
		user us = new user();
		us.setName(Name);
		us.setEmail(email);
		us.setPass(pass);
		us.setGender(gender);
		//3
		us.setLang(lng);
		us.setCountry(country);
		us.setAddress(address);
		
		
	UserDao dao = new UserDao();
	
	//03
	if(dao.isEmailExists(email)) {// aagar eeh true return kar raha he tooh true part me jayega 

		
		//06 and aagar already he tooh yaha pe ek err msg bhejaga
		
		req.setAttribute("err", "Email already exists!!!!");//07 and is err ko le k hum reg.jsp pe le k jayenge
		req.getRequestDispatcher("reg.jsp").forward(req, resp);

		
	}
	else { // 04
		
		//05 aagar kuch nah
	int i = dao.addUser(us);
	if(i>0) {
		
		req.setAttribute("msg", "Registration Sucessfully!!!!");
		req.getRequestDispatcher("reg.jsp").forward(req, resp);
	}
	
	
	}
}
}