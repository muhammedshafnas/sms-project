package com.example.sms;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;


@Controller
public class studentsList {

	@Autowired
	private StudentRepository studentRepository;
	
	@GetMapping("/admin/studentslist")
	public String studentList(Model model) {
		
		
	       
	        	
	        	
	        	
	        
		
		
		List<addStudent> student = studentRepository.findAll();
		model.addAttribute("list1", student);
		
       
		return "studentList";
	}
	
    @Transactional
    
	@GetMapping("/admin/studentslist/{id}")
	public String studentList1(Model model, @PathVariable("id") Long id) {
		
		
	       
	        	
        Optional<addStudent> studentOpt = studentRepository.findById(id);
  	
	        	
	        
		if(studentOpt.isPresent()) {
			
			studentRepository.deleteById(id);
			
			return "studentList";
			
		}
		else {
			
		
		model.addAttribute("error", "No Student Found");
		
       
		return "studentList";
		}
	}
	

}
