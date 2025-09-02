package com.example.sms;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class addResultController {

	@Autowired
	private ResultRepository resultRepository;
	
	@Autowired
	private StudentRepository studentRepository;

	
	@GetMapping("/admin/addresult")
	public String result(Model model,addStudent add) {
		
		List<addStudent> student1 = studentRepository.findAll();
		model.addAttribute("reg", student1);
		
		model.addAttribute("result1", new addResult());		
		return "addResult";
	}
	@PostMapping("/admin/addresult")
	public String Result(Model model,@ModelAttribute("result1") addResult result, RedirectAttributes redirectAttributes, addStudent student,@RequestParam("registernumber") String registernumber) {
		
		
		
		addStudent stud = studentRepository.findByRegisternumber(registernumber);
		
		if(stud == null) {
			
			
			redirectAttributes.addFlashAttribute("error", "invalid registernumber");
			
			return "redirect:/admin/addresult";
		}
		
		result.setRegisternumber(registernumber);
		model.addAttribute("result1", resultRepository.save(result));
		
		redirectAttributes.addFlashAttribute("error1", "result added successfully");
		return "redirect:/admin/addresult";	
	}
	
	
	
}
