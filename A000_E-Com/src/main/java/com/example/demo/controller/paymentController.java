package com.example.demo.controller;

import org.json.JSONObject;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.razorpay.Order;
import com.razorpay.RazorpayClient;
import com.razorpay.RazorpayException;

@RestController
public class paymentController {

	@GetMapping("/payment")
	public ResponseEntity<String> makepayment(@RequestParam("amount")int amt) throws RazorpayException {
		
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
			//pw.append(order.toString());
		
		return ResponseEntity.ok(order.toJson().toString());
	}
}
