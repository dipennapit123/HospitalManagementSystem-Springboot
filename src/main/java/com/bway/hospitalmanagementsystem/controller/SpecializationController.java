package com.bway.hospitalmanagementsystem.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.bway.hospitalmanagementsystem.model.Specialization;

@Controller
public class SpecializationController {

	@GetMapping("/specialization/add")
	public String getPage() {
		return "SpecializationForm";

	}

	@PostMapping("/specialization/save")
	public String saveSpecialization(@ModelAttribute Specialization sp, Model model) {
		model.addAttribute("sp", sp);
		return "SpecializationResult";

	}

}
