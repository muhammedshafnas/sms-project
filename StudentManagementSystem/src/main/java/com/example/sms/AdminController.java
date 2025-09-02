package com.example.sms;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;



@Controller
public class AdminController {
	@Autowired
	private UserRepository userRepository;
	
	@GetMapping("/admin")
	public String LoginPage(Model model) {
		model.addAttribute("user", new User());
		return "admin";
		
	}
	
	
	@PostMapping("/admin")
	public String loginSubmit(Model model,User user,RedirectAttributes redirectAttributes) {
		userRepository.findByEmailAndPassword(user.getEmail(), user.getPassword() );
		
		List<User> valid = userRepository.findByEmailAndPassword(user.getEmail(), user.getPassword());
		

		
		if(valid.isEmpty()) {
			
			redirectAttributes.addFlashAttribute("error", "invalid username or password");
			return "redirect:/admin";
			
			
		}
		else {
			model.addAttribute("user", null );


			return "adminPage";
		}
	}
}
