package com.aditya.controller;

import com.aditya.Entity.Product;
import com.aditya.Repository.ProductRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class ProductController {
    private final ProductRepository repo;

    public ProductController(ProductRepository repo) { this.repo = repo; }

    @GetMapping("/products")
    public String listProducts(Model model) {
        model.addAttribute("products", repo.findAll());
        return "products";
    }

    @GetMapping("/admin")
    public String adminPage(Model model) {
        model.addAttribute("products", repo.findAll());
        model.addAttribute("product", new Product());
        return "admin";
    }

    @PostMapping("/admin/add")
    public String addProduct(@ModelAttribute Product product) {
        repo.save(product);
        return "redirect:/admin";
    }
}
