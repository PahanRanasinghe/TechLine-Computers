package com.techline.spareparts.controller;

import com.techline.spareparts.entity.Product;
import com.techline.spareparts.service.CategoryService;
import com.techline.spareparts.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PathVariable;

import java.security.Principal;
import java.util.List;

@Controller
@RequestMapping("/store")
@RequiredArgsConstructor
public class StoreController {

    private final ProductService productService;
    private final CategoryService categoryService;

    @GetMapping
    public String storeFront(Model model,
            @RequestParam(required = false) String search,
            @RequestParam(required = false) Long categoryId,
            Principal principal) {

        List<Product> products;

        if (search != null && !search.isBlank()) {
            products = productService.search(search);
        } else if (categoryId != null) {
            products = productService.findByCategoryId(categoryId);
        } else {
            products = productService.findAll();
        }

        model.addAttribute("products", products);
        model.addAttribute("categories", categoryService.findAll());
        model.addAttribute("loggedIn", principal != null);
        return "store";
    }

    @GetMapping("/{id}")
    public String productDetails(@PathVariable Long id, Model model) {
        model.addAttribute("product", productService.findById(id));
        return "product-details";
    }
}
