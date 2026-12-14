package com.sample.mvcappnew.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.sample.mvcappnew.models.Product;
import com.sample.mvcappnew.repos.ProductsRepo;

@Controller
@RequestMapping("/products")
public class AddController {

    @Autowired
    ProductsRepo repo;

    @GetMapping("/add")
    public String addProduct() {
        return "add";
    }

    @PostMapping("/add")
    public String saveProduct(@ModelAttribute Product prod) {
        repo.save(prod);
        return "redirect:/";
    }

    
}