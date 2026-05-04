package controller;

import java.io.IOException;

import dao.studentdao;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.student;

@WebServlet("/web")
public class RegServlet3 extends HttpServlet{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		//3-aa data ne leva mate JSP mathii  pacchi en connection kairu dao ma
		String name = req.getParameter("name");
		String email = req.getParameter("email");
		String phone = req.getParameter("phone");
		
		//6-student java ne connect kairu -aapde je student no data lidhelu eene st ma store kairu
		student st = new student();// aane data base sathe connect karva mate student dao ne ek object banaivo
		st.setId(0);
		st.setName(name);
		st.setEmail(email);
		st.setPhone(phone);
		
		
		//7-dao ne connect
		studentdao sd = new studentdao();
		
		//8-pacchi student dao na sd ne lei ne ek new method banaivo addStudent je ma baddha student add thay
		
		int i = sd.addStudent2(st);// pacchi aa addStudent na baddhu stMOdel Store kairu eene lei ne dao ma giya
//15-jena ma int i ne sd sathe connect kari ley 
		//16-jsp ne pacchi massage print kare 
	
		if(i>0) {
	//17-jo if i ma detail hoy tooh msg sucessfyly no msg lei jat eeh sidha$na throw  web ma jay
			req.setAttribute("msg", "sucesfully");//19-web ma data poche etle successfully no msg aave
			//18-17 ma se set kairu eene get karva mate  getRequestDispatcher aana ma web.jsp ne forward kari didhuu
 			req.getRequestDispatcher("web.jsp").forward(req, resp);
		}
		//19 ma INSERT paitu have DISPLAY mate 01 thi chalu
	}

}
