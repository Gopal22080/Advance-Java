package controller;

import java.io.IOException;
import java.util.ArrayList;

import dao.studentdao;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.student;
//04- aana ma display ne lidhuu 
@WebServlet("/display")
public class displayCom extends HttpServlet {

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	//05- baddho data dao che tooh data leva mate ee dao ma jay and aahiya dao.viewStudent no ek method banave
		studentdao dao = new studentdao();
	
		// 0 16- aahi dao ne arrayList ma al ma aad kairy
		ArrayList<student> al = dao.viewStudent();//06-view ne lei na dao ma jahe
	//0 17 al ne lai ne display.jsp ma giyo
	req.setAttribute("deta", al);
	
		req.getRequestDispatcher("display.jsp").forward(req, resp);
	
	
	}
	
}
