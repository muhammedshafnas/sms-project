package com.example.sms;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;



@Controller
public class StudentController {
	@Autowired
	private User1Repository user1Repository;
	
	@GetMapping("/student")
	public String LoginPage(Model model) {
		model.addAttribute("user1", new User1());
		return "student";
		
	}
	
	
	@PostMapping("/student")
	public String loginSubmit(Model model1,User1 user1,RedirectAttributes redirectAttributes) {
		user1Repository.findByEmailAndPassword(user1.getEmail(), user1.getPassword() );
		
		User1 valid2 = user1Repository.findByEmailAndPassword(user1.getEmail(), user1.getPassword());
		

		
		if(valid2 != null) {
			
			model1.addAttribute("user1", valid2.getUsername() );


			return "studentsPage";
		}
		else {
			redirectAttributes.addFlashAttribute("error", "invalid username or password");
			return "redirect:/student";
		}
	}
}
