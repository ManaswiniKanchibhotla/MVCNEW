package com.sample.mvcappnew.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/greet")
public class democontroller {
	@GetMapping
	public String greetUser( Model model)
	{
		model.addAttribute("msg","Good Morning Manu!!");
		return "home";
	}

}
