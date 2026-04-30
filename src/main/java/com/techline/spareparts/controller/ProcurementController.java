package com.techline.spareparts.controller;

import com.techline.spareparts.service.ProductService;
import com.techline.spareparts.service.SupplierService;
import com.techline.spareparts.repository.SupplierProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/procurement")
@RequiredArgsConstructor
public class ProcurementController {

    private final ProductService productService;
    private final SupplierService supplierService;
    private final SupplierProductRepository supplierProductRepository;

    @GetMapping("/price-compare")
    public String priceCompare(@RequestParam(required=false) Long productId, Model model) {
        model.addAttribute("products", productService.findAll());
        model.addAttribute("title", "Price Comparison");

        if (productId != null) {
            model.addAttribute("selectedProduct", productService.findById(productId));
            model.addAttribute("supplierOptions", supplierProductRepository.findByProductId(productId));
        }

        return "procurement/price-compare";
    }
}
