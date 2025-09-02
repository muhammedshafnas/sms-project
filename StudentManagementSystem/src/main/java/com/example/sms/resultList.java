package com.example.sms;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class resultList {

	@Autowired
	private ResultRepository resultRepository;
	
	@GetMapping("/admin/resultlist")
	public String resulttList(Model model) {
		
		List<addResult> result = resultRepository.findAll();
		model.addAttribute("list", result);
		
		return "resultList";
	}
}