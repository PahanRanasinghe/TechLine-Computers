package com.techline.spareparts.controller;

import com.techline.spareparts.entity.ServiceTicket;
import com.techline.spareparts.entity.WarrantyClaim;
import com.techline.spareparts.service.CustomerService;
import com.techline.spareparts.service.EmailService;
import com.techline.spareparts.service.NotificationService;
import com.techline.spareparts.service.ProductService;
import com.techline.spareparts.service.SaleService;
import com.techline.spareparts.service.ServiceTicketService;
import com.techline.spareparts.service.WarrantyClaimService;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@Controller
@RequestMapping("/warranty")
@RequiredArgsConstructor
public class WarrantyController {

    private final ServiceTicketService serviceTicketService;
    private final WarrantyClaimService warrantyClaimService;
    private final CustomerService customerService;
    private final SaleService saleService;
    private final ProductService productService;
    private final EmailService emailService;
    private final NotificationService notificationService;

    // ─── Dashboard ────────────────────────────────────────────────────────────

    @GetMapping
    public String home(Model model) {
        model.addAttribute("tickets", serviceTicketService.findAll());
        model.addAttribute("claims", warrantyClaimService.findAll());
        model.addAttribute("title", "Warranty & Service");
        return "warranty/home";
    }

    // ─── Service Tickets ──────────────────────────────────────────────────────

    @GetMapping("/tickets")
    public String tickets(Model model) {
        model.addAttribute("tickets", serviceTicketService.findAll());
        model.addAttribute("title", "Service Tickets");
        return "warranty/tickets";
    }

    @GetMapping("/tickets/new")
    public String newTicket(Model model) {
        model.addAttribute("ticket", new ServiceTicket());
        model.addAttribute("customers", customerService.findAll());
        model.addAttribute("sales", saleService.findAll());
        model.addAttribute("products", productService.findAll());
        model.addAttribute("title", "New Service Ticket");
        return "warranty/ticket-form";
    }

    @GetMapping("/tickets/edit/{id}")
    public String editTicket(@PathVariable Long id, Model model) {
        model.addAttribute("ticket", serviceTicketService.findById(id));
        model.addAttribute("customers", customerService.findAll());
        model.addAttribute("sales", saleService.findAll());
        model.addAttribute("products", productService.findAll());
        model.addAttribute("title", "Edit Service Ticket");
        return "warranty/ticket-form";
    }

    @PostMapping("/tickets/save")
    public String saveTicket(@ModelAttribute ServiceTicket ticket,
                             @RequestParam(required = false) Long customerId,
                             @RequestParam(required = false) Long saleId,
                             @RequestParam(required = false) Long productId) {
        if (customerId != null) ticket.setCustomer(customerService.findById(customerId));
        if (saleId != null) ticket.setSale(saleService.findById(saleId));
        if (productId != null) ticket.setProduct(productService.findById(productId));
        if (ticket.getStatus() == null) ticket.setStatus(ServiceTicket.ServiceTicketStatus.OPEN);
        serviceTicketService.save(ticket);
        return "redirect:/warranty/tickets";
    }

    /** CSR: show status-update form for a specific service ticket */
    @GetMapping("/tickets/{id}/update")
    public String showTicketUpdate(@PathVariable Long id, Model model) {
        model.addAttribute("ticket", serviceTicketService.findById(id));
        model.addAttribute("title", "Update Service Ticket");
        return "warranty/ticket-update";
    }

    /** CSR: save updated ticket status and optionally send email */
    @PostMapping("/tickets/{id}/update")
    public String updateTicketStatus(
            @PathVariable Long id,
            @RequestParam String status,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dueDate,
            @RequestParam(required = false) String notes) {

        ServiceTicket ticket = serviceTicketService.findById(id);
        ServiceTicket.ServiceTicketStatus newStatus = ServiceTicket.ServiceTicketStatus.valueOf(status);
        ServiceTicket.ServiceTicketStatus oldStatus = ticket.getStatus();

        ticket.setStatus(newStatus);
        if (dueDate != null) ticket.setDueDate(dueDate.atStartOfDay());
        if (notes != null && !notes.isBlank()) ticket.setDescription(notes);
        serviceTicketService.save(ticket);

        // Send email only on meaningful terminal/progress transitions
        if (oldStatus != newStatus &&
                (newStatus == ServiceTicket.ServiceTicketStatus.COMPLETED ||
                 newStatus == ServiceTicket.ServiceTicketStatus.CANCELLED ||
                 newStatus == ServiceTicket.ServiceTicketStatus.IN_PROGRESS)) {
            emailService.sendTicketStatusUpdated(ticket);
        }

        // Notify the customer about the status change
        if (oldStatus != newStatus && ticket.getCustomer() != null
                && ticket.getCustomer().getEmail() != null) {
            notificationService.notifyByEmail(
                    ticket.getCustomer().getEmail(),
                    "Your service ticket #" + id + " status has been updated to " + newStatus + ".",
                    "/notifications");
        }

        return "redirect:/warranty?ticketUpdated=" + id;
    }

    // ─── Warranty Claims ──────────────────────────────────────────────────────

    @GetMapping("/claims")
    public String claims(Model model) {
        model.addAttribute("claims", warrantyClaimService.findAll());
        model.addAttribute("title", "Warranty Claims");
        return "warranty/claims";
    }

    @GetMapping("/claims/new")
    public String newClaim(Model model) {
        model.addAttribute("claim", new WarrantyClaim());
        model.addAttribute("tickets", serviceTicketService.findAll());
        model.addAttribute("title", "New Warranty Claim");
        return "warranty/claim-form";
    }

    @PostMapping("/claims/save")
    public String saveClaim(@ModelAttribute WarrantyClaim claim,
                           @RequestParam(required = false) Long serviceTicketId,
                           @RequestParam(required = false) Long saleItemId) {
        if (serviceTicketId != null) claim.setServiceTicket(serviceTicketService.findById(serviceTicketId));
        if (claim.getStatus() == null) claim.setStatus(WarrantyClaim.WarrantyClaimStatus.SUBMITTED);
        warrantyClaimService.save(claim);
        return "redirect:/warranty/claims";
    }

    /** CSR: show status-update form for a specific warranty claim */
    @GetMapping("/claims/{id}/update")
    public String showClaimUpdate(@PathVariable Long id, Model model) {
        model.addAttribute("claim", warrantyClaimService.findById(id));
        model.addAttribute("title", "Update Warranty Claim");
        return "warranty/claim-update";
    }

    /** CSR: save updated claim status and send APPROVED or REJECTED email */
    @PostMapping("/claims/{id}/update")
    public String updateClaimStatus(
            @PathVariable Long id,
            @RequestParam String status,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate estimatedFinishDate,
            @RequestParam(required = false) String rejectionReason,
            @RequestParam(required = false) String notes) {

        WarrantyClaim claim = warrantyClaimService.findById(id);
        WarrantyClaim.WarrantyClaimStatus newStatus = WarrantyClaim.WarrantyClaimStatus.valueOf(status);
        WarrantyClaim.WarrantyClaimStatus oldStatus = claim.getStatus();

        claim.setStatus(newStatus);
        if (estimatedFinishDate != null) claim.setEstimatedFinishDate(estimatedFinishDate);
        if (rejectionReason != null && !rejectionReason.isBlank()) claim.setRejectionReason(rejectionReason);
        if (notes != null && !notes.isBlank()) claim.setNotes(notes);
        warrantyClaimService.save(claim);

        // Trigger email on status transitions
        if (oldStatus != newStatus) {
            if (newStatus == WarrantyClaim.WarrantyClaimStatus.APPROVED) {
                emailService.sendClaimApproved(claim);
            } else if (newStatus == WarrantyClaim.WarrantyClaimStatus.REJECTED) {
                emailService.sendClaimRejected(claim);
            }
        }

        // Notify the customer about the status change
        if (oldStatus != newStatus && claim.getCustomerEmail() != null) {
            notificationService.notifyByEmail(
                    claim.getCustomerEmail(),
                    "Your warranty claim #" + id + " status has been updated to " + newStatus + ".",
                    "/notifications");
        }

        return "redirect:/warranty?claimUpdated=" + id;
    }
}
