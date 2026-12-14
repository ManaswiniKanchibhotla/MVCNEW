
package com.sample.mvcappnew.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

import com.sample.mvcappnew.models.Product;
import com.sample.mvcappnew.repos.ProductsRepo;

@Controller
@RequestMapping("/")
public class Dashboardcontroller {

    @Autowired
    ProductsRepo repo;

    @GetMapping
    public String getProducts(Model model)
    {
        List<Product> prods = repo.findAll();

        for(var prod : repo.findAll())
        {
            System.out.println(prod);
        }

        model.addAttribute("products", prods);

        return "index";
    }

    @GetMapping("/addProduct")
    public String addProduct()
    {
        return "add";
    }

    @PostMapping("/products/save")
    public String saveProduct(@ModelAttribute Product prod)
    {
        repo.save(prod);

        return "redirect:/";
    }

}
