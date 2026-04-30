package com.techline.spareparts.controller;

import com.techline.spareparts.entity.Sale;
import com.techline.spareparts.service.SaleService;
import com.techline.spareparts.service.InvoicePdfService;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/order")
@RequiredArgsConstructor
public class OrderController {

    private final SaleService saleService;
    private final InvoicePdfService invoicePdfService;

    @GetMapping("/success/{id}")
    public String orderSuccess(@PathVariable Long id, Model model) {
        Sale sale = saleService.findById(id);
        model.addAttribute("sale", sale);
        return "order-success";
    }

    @GetMapping("/invoice/{id}")
    public ResponseEntity<byte[]> downloadInvoice(@PathVariable Long id) {
        Sale sale = saleService.findById(id);
        byte[] pdf = invoicePdfService.generateInvoicePdf(sale);

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=invoice-" + id + ".pdf")
                .contentType(MediaType.APPLICATION_PDF)
                .body(pdf);
    }
}
