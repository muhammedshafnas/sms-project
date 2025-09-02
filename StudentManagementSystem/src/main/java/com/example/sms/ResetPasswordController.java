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
public class ResetPasswordController {
	
	@Autowired
	private UserRepository userRepository;

	@GetMapping("/admin/resetpassword")
	public String ResetPassword(Model model,User user) {
		
		model.addAttribute("reset", new User());
		
		return "resetPassword";
	}
	
	@PostMapping("/admin/resetpassword")
	
	public String Reset(Model model,User user,RedirectAttributes redirectAttributes,@RequestParam("password") String newpassword ) {
		
		
		User ValidReset1 = userRepository.findByEmail(user.getEmail());

		if(ValidReset1 != null) {
			
			
			ValidReset1.setPassword(newpassword);
			redirectAttributes.addFlashAttribute("reset", userRepository.save(ValidReset1));
			redirectAttributes.addFlashAttribute("error", "Successfully Resetted");

			
			return "redirect:/admin/resetpassword";
		}
		redirectAttributes.addFlashAttribute("error1", "Invalid Email Address");

		return "redirect:/admin/resetpassword";
	}
}
