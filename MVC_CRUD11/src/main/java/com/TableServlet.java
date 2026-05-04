package com;

import java.io.IOException;

import dao.TableDao;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Table;
@WebServlet("/Teble")
public class TableServlet extends HttpServlet {

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	
	String name = req.getParameter("name");
	String email=req.getParameter("email");
	String phone = req.getParameter("phone");
	
	Table td = new Table();
	td.setId(0);
	td.setName(name);
	td.setEmail(email);
	td.setPhone(phone);
	
	TableDao Dao = new TableDao();
	int i = Dao.addTable(td);
	
	//int i = 0;
	if (i>0) {
		req.setAttribute("msg", "done");
		req.getRequestDispatcher("Table.jsp").forward(req, resp);
	}
	}
}
