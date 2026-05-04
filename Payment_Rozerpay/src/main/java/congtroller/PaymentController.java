package congtroller;

import java.io.IOException;
import java.io.PrintWriter;

import org.json.JSONObject;
                           
import com.razorpay.Order;
import com.razorpay.RazorpayClient;
import com.razorpay.RazorpayException;


import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;



@WebServlet("/payment")
public class PaymentController extends HttpServlet{
// rt- me joo Objects ko bhejne k liye PrintWriter ka use kiya
	
	
	
	public void doGet(HttpServletRequest req, HttpServletResponse resp) 
			throws ServletException, IOException{
		
		int amt=Integer.parseInt(req.getParameter("amt"));
			PrintWriter pw = resp.getWriter();
			try {
				RazorpayClient razorpay = new RazorpayClient("rzp_test_SWcDmkbpckrjPv", "89oMPYXc2mpRj23urZ72UmX1");
				JSONObject orderRequest = new JSONObject();
				orderRequest.put("amount",50000); // Amount is in currency subunits. 
				orderRequest.put("currency","INR");// inr mee 50000 ka 500rs hua
				orderRequest.put("receipt", "receipt#1");
				JSONObject notes = new JSONObject();
				notes.put("notes_key_1","Tea, Earl Grey, Hot");
				orderRequest.put("notes",notes);

				Order order = razorpay.orders.create(orderRequest);
				//System.out.println(order);
				pw.append(order.toString());
			} catch (RazorpayException e){
				// TODO: handle exception
				e.printStackTrace();
			}
			
		}
	}
