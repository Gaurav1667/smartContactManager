package com.smart.smartContactManager.Controller;

import java.util.Random;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.smart.smartContactManager.service.EmailService;

@Controller
public class ForgotController {
	
	//To avoid repetation of OTP
	//This will generate new Random OTP Every timr
	Random random = new Random(1000);
	
	@Autowired
	private EmailService emailService;

	//open Email Form
	@RequestMapping("/forgot")
	public String openEmailForm() {
		return "forgot_email_form";
	}
	
	@PostMapping("/send-otp")
	public String sendOTP(@RequestParam("email") String email,HttpSession session) {
		
		System.out.println("Current User is "+email);
		
		
		int OTP = random.nextInt(999999);
		
		System.out.println("OTP Is : "+OTP);
		
		//code top send OTP to email
		
		String subject = "OTP From SCM";
		String message = "<h1> OTP = "+OTP+"</h1>";
		String to =email;
		
		boolean flag = this.emailService.sendEmail(subject,message,to);
		
		if(flag)
		{
			return "verifyOtp";
			
		}
		else
		{
			session.setAttribute("messgae", "cheack Your email Id..");
			
		}
		return "forgot_email_form";
	}
}
