package com.example.sms;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;


@Controller
public class ResetPasswordController1 {
	
	@Autowired
	private User1Repository user1Repository;

	@GetMapping("/student/resetpassword")
	public String ResetPassword(Model model,User1 user) {
		
		model.addAttribute("reset", new User1());
		
		return "resetPassword1";
	}
	
	@PostMapping("/student/resetpassword")
	
	public String Reset(Model model,User1 user,RedirectAttributes redirectAttributes,@RequestParam("password") String newpassword ) {
		
		
		User1 ValidReset3 = user1Repository.findByEmail(user.getEmail());

		if(ValidReset3 != null) {
			
			
			ValidReset3.setPassword(newpassword);
			redirectAttributes.addFlashAttribute("reset", user1Repository.save(ValidReset3));
			redirectAttributes.addFlashAttribute("error", "Successfully Resetted");

			
			return "redirect:/student/resetpassword";
		}
		redirectAttributes.addFlashAttribute("error1", "Invalid Email Address");

		return "redirect:/student/resetpassword";
	}
}

