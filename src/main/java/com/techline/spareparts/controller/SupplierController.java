package com.techline.spareparts.controller;

import com.techline.spareparts.entity.PurchaseOrder;
import com.techline.spareparts.entity.Supplier;
import com.techline.spareparts.entity.SupplierPayment;
import com.techline.spareparts.service.ProductService;
import com.techline.spareparts.service.PurchaseOrderService;
import com.techline.spareparts.service.SupplierPaymentService;
import com.techline.spareparts.service.SupplierService;
import com.techline.spareparts.entity.SupplierProduct;
import com.techline.spareparts.repository.SupplierProductRepository;
import lombok.RequiredArgsConstructor;
import com.techline.spareparts.repository.SupplierPaymentRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@Controller
@RequestMapping("/suppliers")
@RequiredArgsConstructor
public class SupplierController {

    private final SupplierService supplierService;
    private final PurchaseOrderService purchaseOrderService;
    private final SupplierPaymentService supplierPaymentService;
    private final ProductService productService;
    private final SupplierProductRepository supplierProductRepository;

    private final SupplierPaymentRepository supplierPaymentRepository;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("suppliers", supplierService.findAll());
        model.addAttribute("title", "Suppliers");
        return "suppliers/list";
    }

    @GetMapping("/new")
    public String newSupplier(Model model) {
        model.addAttribute("supplier", new Supplier());
        model.addAttribute("title", "Add Supplier");
        return "suppliers/form";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {
        model.addAttribute("supplier", supplierService.findById(id));
        model.addAttribute("title", "Edit Supplier");
        return "suppliers/form";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute Supplier supplier) {
        supplierService.save(supplier);
        return "redirect:/suppliers";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        supplierService.deleteById(id);
        return "redirect:/suppliers";
    }

    @GetMapping("/{id}/orders")
    public String orders(@PathVariable Long id, Model model) {
        model.addAttribute("supplier", supplierService.findById(id));
        model.addAttribute("orders", purchaseOrderService.findAll().stream()
                .filter(po -> po.getSupplier().getId().equals(id))
                .toList());
        model.addAttribute("title", "Purchase Orders");
        return "suppliers/orders";
    }

    @GetMapping("/orders/new")
    public String newOrder(Model model) {
        PurchaseOrder order = new PurchaseOrder();
        order.setItems(new ArrayList<>());
        model.addAttribute("order", order);
        model.addAttribute("suppliers", supplierService.findAll());
        model.addAttribute("products", productService.findAll());
        model.addAttribute("title", "New Purchase Order");
        return "suppliers/order-form";
    }

    @GetMapping("/{id}/payments")
    public String payments(@PathVariable Long id, Model model) {
        Supplier supplier = supplierService.findById(id);
        model.addAttribute("supplier", supplier);
        model.addAttribute("payments", supplierPaymentService.findBySupplierId(id));
        
        java.math.BigDecimal totalDelivered = purchaseOrderService.findAll().stream()
            .filter(po -> po.getSupplier().getId().equals(id) && po.getStatus() == PurchaseOrder.PurchaseOrderStatus.DELIVERED)
            .map(PurchaseOrder::getTotalAmount)
            .reduce(java.math.BigDecimal.ZERO, java.math.BigDecimal::add);
        
        java.math.BigDecimal totalPaid = supplierPaymentService.findBySupplierId(id).stream()
            .map(SupplierPayment::getAmount)
            .reduce(java.math.BigDecimal.ZERO, java.math.BigDecimal::add);
            
        model.addAttribute("balance", totalDelivered.subtract(totalPaid));
        model.addAttribute("title", "Payment History & Balances");
        return "suppliers/payments";
    }

    @PostMapping("/{id}/payments/add")
    public String addPayment(@PathVariable Long id, @RequestParam java.math.BigDecimal amount, @RequestParam String reference) {
        Supplier supplier = supplierService.findById(id);
        SupplierPayment payment = new SupplierPayment();
        payment.setSupplier(supplier);
        payment.setAmount(amount);
        payment.setPaymentDate(java.time.LocalDateTime.now());
        payment.setReference(reference);
        supplierPaymentRepository.save(payment);
        return "redirect:/suppliers/" + id + "/payments";
    }

    @PostMapping("/orders/save")
    public String saveOrder(@RequestParam Long supplierId, @RequestParam String items) {
        if (items == null || items.isBlank()) return "redirect:/suppliers/orders/new?error=empty";
        purchaseOrderService.createOrder(supplierId, items);
        return "redirect:/suppliers";
    }

    @GetMapping("/orders")
    public String allOrders(Model model) {
        model.addAttribute("orders", purchaseOrderService.findAll());
        model.addAttribute("title", "All Purchase Orders");
        return "suppliers/order-list";
    }
    @GetMapping("/{id}/catalog")
    public String catalog(@PathVariable Long id, Model model) {
        model.addAttribute("supplier", supplierService.findById(id));
        model.addAttribute("products", productService.findAll());
        model.addAttribute("catalog", supplierProductRepository.findBySupplierId(id));
        model.addAttribute("title", "Supplier Catalog");
        return "suppliers/catalog";
    }

    @PostMapping("/{id}/catalog/add")
    public String addToCatalog(@PathVariable Long id, @RequestParam Long productId, @RequestParam java.math.BigDecimal price, @RequestParam(required=false) String supplierCode) {
        Supplier supplier = supplierService.findById(id);
        com.techline.spareparts.entity.Product product = productService.findById(productId);
        
        SupplierProduct sp = new SupplierProduct();
        sp.setSupplier(supplier);
        sp.setProduct(product);
        sp.setSupplierPrice(price);
        sp.setSupplierProductCode(supplierCode);
        
        supplierProductRepository.save(sp);
        return "redirect:/suppliers/" + id + "/catalog";
    }

    @PostMapping("/orders/{id}/status")
    public String updateOrderStatus(@PathVariable Long id, @RequestParam PurchaseOrder.PurchaseOrderStatus status, @RequestParam(required = false) String redirectUrl) {
        purchaseOrderService.setStatus(id, status);
        if (redirectUrl != null) {
            return "redirect:" + redirectUrl;
        }
        return "redirect:/suppliers/orders";
    }

    @GetMapping("/orders/{id}/invoice")
    public String viewInvoice(@PathVariable Long id, Model model) {
        PurchaseOrder order = purchaseOrderService.findById(id);
        model.addAttribute("order", order);
        model.addAttribute("invoiceNumber", String.format("#INV-%05d", id));
        model.addAttribute("title", "Invoice #" + id);
        return "suppliers/invoice";
    }
}
