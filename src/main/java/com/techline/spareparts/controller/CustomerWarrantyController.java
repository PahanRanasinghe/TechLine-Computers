package com.techline.spareparts.controller;

import com.techline.spareparts.entity.AppUser;
import com.techline.spareparts.entity.Customer;
import com.techline.spareparts.entity.Product;
import com.techline.spareparts.entity.ServiceTicket;
import com.techline.spareparts.entity.WarrantyClaim;
import com.techline.spareparts.repository.CustomerRepository;
import com.techline.spareparts.repository.SaleItemRepository;
import com.techline.spareparts.repository.UserRepository;
import com.techline.spareparts.service.NotificationService;
import com.techline.spareparts.service.ServiceTicketService;
import com.techline.spareparts.service.WarrantyClaimService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Controller
@RequiredArgsConstructor
public class CustomerWarrantyController {

    private final WarrantyClaimService warrantyClaimService;
    private final ServiceTicketService serviceTicketService;
    private final CustomerRepository customerRepository;
    private final NotificationService notificationService;
    private final UserRepository userRepository;
    private final SaleItemRepository saleItemRepository;

    // ─── Warranty Claim (existing) ────────────────────────────────────────────

    @GetMapping("/customer-warranty")
    public String showClaimForm(Model model, Authentication authentication) {

        if (authentication != null && authentication.isAuthenticated()
                && !"anonymousUser".equals(authentication.getPrincipal().toString())) {

            Optional<AppUser> optUser = userRepository.findByUsername(authentication.getName());
            if (optUser.isPresent()) {
                AppUser user = optUser.get();

                // Pre-fill full name
                String fullName = "";
                if (user.getFirstName() != null) fullName += user.getFirstName();
                if (user.getLastName() != null && !user.getLastName().isBlank())
                    fullName += (fullName.isBlank() ? "" : " ") + user.getLastName();
                model.addAttribute("customerFullName", fullName);

                // Pre-fill email
                model.addAttribute("customerEmail", user.getEmail() != null ? user.getEmail() : "");

                // Load purchased products for the dropdown
                List<Product> purchasedProducts = Collections.emptyList();
                if (user.getEmail() != null) {
                    Optional<Customer> optCustomer = customerRepository.findFirstByEmail(user.getEmail());
                    if (optCustomer.isPresent()) {
                        purchasedProducts = saleItemRepository
                                .findDistinctProductsByCustomerId(optCustomer.get().getId());
                    }
                }
                model.addAttribute("purchasedProducts", purchasedProducts);
            }
        }

        return "customer-warranty";
    }

    @PostMapping("/customer-warranty/submit")
    public String submitClaim(@ModelAttribute WarrantyClaim claim,
                              Authentication authentication,
                              org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes) {
        
        if (claim.getCustomerEmail() == null || !claim.getCustomerEmail().contains("@")) {
            redirectAttributes.addFlashAttribute("error", "Enter a valid email");
            redirectAttributes.addFlashAttribute("claimFormData", claim);
            return "redirect:/customer-warranty";
        }
        claim.setStatus(WarrantyClaim.WarrantyClaimStatus.SUBMITTED);
        WarrantyClaim saved = warrantyClaimService.save(claim);

        // Notify the customer — prefer the logged-in username, fall back to email lookup
        if (authentication != null && authentication.isAuthenticated()
                && !"anonymousUser".equals(authentication.getPrincipal().toString())) {
            notificationService.notify(
                    authentication.getName(),
                    "Your warranty claim #" + saved.getId() + " has been submitted successfully. We'll review it shortly.",
                    "/notifications");
        } else {
            notificationService.notifyByEmail(
                    claim.getCustomerEmail(),
                    "Your warranty claim #" + saved.getId() + " has been submitted successfully. We'll review it shortly.",
                    "/notifications");
        }

        // Notify all CSR / Admin users
        notificationService.notifyAllByRole("ROLE_ADMIN",
                "New warranty claim #" + saved.getId() + " submitted by " +
                        (claim.getCustomerName() != null ? claim.getCustomerName() : "a customer") + ".",
                "/warranty/claims/" + saved.getId() + "/update");

        return "redirect:/customer-warranty?success=true";
    }

    // ─── Service Ticket (customer flow) ───────────────────────────────────────

    @GetMapping("/customer-service-ticket")
    public String showServiceTicketForm(Model model, Authentication authentication) {

        if (authentication != null && authentication.isAuthenticated()
                && !"anonymousUser".equals(authentication.getPrincipal().toString())) {

            Optional<AppUser> optUser = userRepository.findByUsername(authentication.getName());
            if (optUser.isPresent()) {
                AppUser user = optUser.get();

                // Pre-fill full name
                String fullName = "";
                if (user.getFirstName() != null) fullName += user.getFirstName();
                if (user.getLastName() != null && !user.getLastName().isBlank())
                    fullName += (fullName.isBlank() ? "" : " ") + user.getLastName();
                model.addAttribute("customerFullName", fullName);

                // Pre-fill email
                model.addAttribute("customerEmail", user.getEmail() != null ? user.getEmail() : "");

                // Load purchased products for the dropdown
                List<Product> purchasedProducts = Collections.emptyList();
                if (user.getEmail() != null) {
                    Optional<Customer> optCustomer = customerRepository.findFirstByEmail(user.getEmail());
                    if (optCustomer.isPresent()) {
                        purchasedProducts = saleItemRepository
                                .findDistinctProductsByCustomerId(optCustomer.get().getId());
                    }
                }
                model.addAttribute("purchasedProducts", purchasedProducts);
            }
        }

        return "customer-service-ticket";
    }

    @PostMapping("/customer-service-ticket/submit")
    public String submitServiceTicket(
            @RequestParam String customerName,
            @RequestParam String customerEmail,
            @RequestParam String productCode,
            @RequestParam String description,
            Authentication authentication) {

        // Find or create a Customer record so ServiceTicket's FK constraint is satisfied
        Customer customer = customerRepository.findFirstByEmail(customerEmail)
                .orElseGet(() -> customerRepository.save(
                        Customer.builder()
                                .name(customerName)
                                .email(customerEmail)
                                .build()
                ));

        ServiceTicket ticket = new ServiceTicket();
        ticket.setCustomer(customer);
        ticket.setDescription("[" + productCode + "] " + description);
        ticket.setStatus(ServiceTicket.ServiceTicketStatus.OPEN);
        ticket.setServiceType(ServiceTicket.ServiceType.WARRANTY_CLAIM);
        ServiceTicket saved = serviceTicketService.save(ticket);

        // Notify the customer — prefer logged-in username, fall back to email lookup
        if (authentication != null && authentication.isAuthenticated()
                && !"anonymousUser".equals(authentication.getPrincipal().toString())) {
            notificationService.notify(
                    authentication.getName(),
                    "Your service ticket #" + saved.getId() + " has been submitted successfully. Our team will look into it.",
                    "/notifications");
        } else {
            notificationService.notifyByEmail(
                    customerEmail,
                    "Your service ticket #" + saved.getId() + " has been submitted successfully. Our team will look into it.",
                    "/notifications");
        }

        // Notify all CSR / Admin users
        notificationService.notifyAllByRole("ROLE_ADMIN",
                "New service ticket #" + saved.getId() + " submitted by " + customerName + ".",
                "/warranty/tickets/" + saved.getId() + "/update");

        return "redirect:/customer-service-ticket?success=true";
    }
}
