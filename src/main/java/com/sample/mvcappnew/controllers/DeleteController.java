package com.sample.mvcappnew.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import com.sample.mvcappnew.repos.ProductsRepo;

@Controller
@RequestMapping("/products/delete")
public class DeleteController {
	@Autowired
	ProductsRepo repo;
	@GetMapping("/{id}")
	public String deleteById(@PathVariable int id)
	{
		repo.deleteById(id);
		return "redirect:/";
	}

}
