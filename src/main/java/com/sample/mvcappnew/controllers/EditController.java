package com.sample.mvcappnew.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.sample.mvcappnew.models.Product;
import com.sample.mvcappnew.repos.ProductsRepo;



@Controller
@RequestMapping("/products/edit")
public class EditController {
	@Autowired
	ProductsRepo repo;
	
	@GetMapping("/{id}")
	public String editProduct(@PathVariable int id, Model model) {
		var prod=repo.findById(id);
		if(prod.isPresent()) {
			model.addAttribute("product", prod);
			return "edit";
		}
		return "redirect:/";
	}
	
	 @PostMapping
	    public String updateProduct(@ModelAttribute Product prod) {
		 	System.out.println(prod);
	        repo.save(prod);
	        return "redirect:/";
	    }
	

}