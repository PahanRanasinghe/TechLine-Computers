package com.techline.spareparts.controller;

import com.techline.spareparts.entity.AppUser;
import com.techline.spareparts.entity.Customer;
import com.techline.spareparts.entity.Sale;
import com.techline.spareparts.repository.CustomerRepository;
import com.techline.spareparts.repository.SaleRepository;
import com.techline.spareparts.repository.UserRepository;
import com.techline.spareparts.service.CategoryService;
import com.techline.spareparts.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

/**
 * Home Controller for TechLine Computers
 * Handles main landing page and customer profile
 *
 * @author IT_WD_ITP_17
 */
@Controller
@RequiredArgsConstructor
public class HomeController {

    private final ProductService productService;
    private final CategoryService categoryService;
    private final UserRepository userRepository;
    private final CustomerRepository customerRepository;
    private final SaleRepository saleRepository;
    private final PasswordEncoder passwordEncoder;

    @GetMapping("/")
    public String home(Model model, Authentication authentication,
                       @RequestParam(required = false) Long categoryId) {
        model.addAttribute("products", categoryId != null
                ? productService.findByCategoryId(categoryId)
                : productService.findAll());
        model.addAttribute("categories", categoryService.findAll());
        boolean loggedIn = authentication != null && authentication.isAuthenticated()
                && !authentication.getPrincipal().toString().equals("anonymousUser");
        model.addAttribute("loggedIn", loggedIn);
        return "index";
    }

    @GetMapping("/admin")
    public String adminDashboard() {
        return "admin-dashboard";
    }

    @GetMapping("/profile")
    public String customerProfile(Model model, Authentication authentication) {
        if (authentication == null || !authentication.isAuthenticated()) {
            return "redirect:/login";
        }
        String username = authentication.getName();
        userRepository.findByUsername(username).ifPresent(user -> model.addAttribute("user", user));
        return "customer-profile";
    }

    @PostMapping("/profile")
    public String updateProfile(Authentication authentication,
                                @RequestParam String firstName,
                                @RequestParam String lastName,
                                @RequestParam String email,
                                @RequestParam String address,
                                @RequestParam String contactNumber,
                                @RequestParam(required = false) String newPassword,
                                RedirectAttributes redirectAttributes) {

        if (authentication == null || !authentication.isAuthenticated()) {
            return "redirect:/login";
        }

        // Validate phone: exactly 10 digits
        if (contactNumber == null || !contactNumber.matches("[0-9]{10}")) {
            redirectAttributes.addFlashAttribute("errorMsg", "Contact number must be exactly 10 digits.");
            return "redirect:/profile";
        }

        String username = authentication.getName();
        Optional<AppUser> optUser = userRepository.findByUsername(username);
        if (optUser.isEmpty()) {
            return "redirect:/login";
        }

        AppUser user = optUser.get();
        user.setFirstName(firstName);
        user.setLastName(lastName);
        user.setEmail(email);
        user.setAddress(address);
        user.setContactNumber(contactNumber);

        if (newPassword != null && !newPassword.isBlank()) {
            user.setPassword(passwordEncoder.encode(newPassword));
        }

        userRepository.save(user);

        // Sync matching Customer record (matched by email)
        Optional<Customer> optCustomer = customerRepository.findFirstByEmail(email);
        if (optCustomer.isPresent()) {
            Customer customer = optCustomer.get();
            customer.setName(firstName + " " + lastName);
            customer.setPhone(contactNumber);
            customer.setAddress(address);
            customerRepository.save(customer);
        }

        redirectAttributes.addFlashAttribute("successMsg", "Profile updated successfully!");
        return "redirect:/profile";
    }

    @GetMapping("/purchase-history")
    public String purchaseHistory(Model model, Authentication authentication) {
        if (authentication == null || !authentication.isAuthenticated()) {
            return "redirect:/login";
        }

        List<Sale> sales = Collections.emptyList();
        String username = authentication.getName();
        Optional<AppUser> optUser = userRepository.findByUsername(username);
        if (optUser.isPresent() && optUser.get().getEmail() != null) {
            Optional<Customer> optCustomer = customerRepository.findFirstByEmail(optUser.get().getEmail());
            if (optCustomer.isPresent()) {
                sales = saleRepository.findByCustomerIdOrderBySaleDateDesc(optCustomer.get().getId());
            }
        }

        model.addAttribute("sales", sales);
        return "sales/purchase-history";
    }
}