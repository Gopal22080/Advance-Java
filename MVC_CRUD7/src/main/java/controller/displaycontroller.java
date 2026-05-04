package controller;

import java.io.IOException;
import java.util.ArrayList;

import dao.reqDao;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Req;

@WebServlet("/display")
public class displaycontroller extends HttpServlet{

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        reqDao rd = new reqDao(); // Operation karva mate dao ma giyoo je ma student ne view kare
        ArrayList<Req> al = rd.viewReq();
        req.setAttribute("deta", al); 
        req.getRequestDispatcher("display.jsp").forward(req, resp);//servlet le k bheje ga
	
	}
}
