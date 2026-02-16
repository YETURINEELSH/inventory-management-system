package com.inventory.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.inventory.model.Product;
import com.inventory.service.ProductService;

@Controller
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private ProductService service;

    @GetMapping
    public String viewProducts(Model model) {
        model.addAttribute("products", service.getAllProducts());
        model.addAttribute("product", new Product());
        return "product";
    }

    @PostMapping("/add")
    public String addProduct(@ModelAttribute Product product,
                             RedirectAttributes redirectAttributes) {
        service.addProduct(product);
        redirectAttributes.addFlashAttribute("success", "Product added successfully");
        return "redirect:/products";
    }

    @PostMapping("/sell")
    public String sellProduct(@RequestParam Long id,
                              @RequestParam int quantity,
                              RedirectAttributes redirectAttributes) {

        try {
            String message = service.sellProduct(id, quantity);

            if (message.startsWith("⚠")) {
                redirectAttributes.addFlashAttribute("alert", message);
            } else {
                redirectAttributes.addFlashAttribute("success", message);
            }

        } catch (RuntimeException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }

        return "redirect:/products";
    }
}
