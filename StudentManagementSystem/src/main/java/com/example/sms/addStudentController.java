package com.example.sms;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class addStudentController {

	@Autowired
	private StudentRepository studentRepository;
	
	@GetMapping("/admin/addstudent")
	public String addstudent(Model model) {
		
		model.addAttribute("user", new addStudent());
		
		
		return "addStudent";
	}
	
	@PostMapping("/admin/addstudent")
	public String AddStudent(Model model, addStudent add, RedirectAttributes redirectAttributes ) {
		
		
		
		 if ( studentRepository.findByRegisternumber(add.getRegisternumber())==null) {
		        
        	 redirectAttributes.addFlashAttribute("user",studentRepository.save(add));
             redirectAttributes.addFlashAttribute("error1","Registered Successfully");
             
             return "redirect:/admin/addstudent";
        	
        }
       
        
        redirectAttributes.addFlashAttribute("error1", "Username already exists");
        return "redirect:/admin/addstudent";
	}
}
