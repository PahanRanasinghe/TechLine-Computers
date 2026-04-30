package com.techline.spareparts.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class LoginController {

    @Autowired
    private com.techline.spareparts.repository.UserRepository userRepository;

    @Autowired
    private com.techline.spareparts.repository.CustomerRepository customerRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/register")
    public String register() {
        return "register";
    }

    @PostMapping("/register")
    public String processRegister(@RequestParam String firstName, @RequestParam String lastName,
            @RequestParam String email, @RequestParam String address,
            @RequestParam String contactNumber,
            @RequestParam String username, @RequestParam String password,
            @RequestParam(defaultValue = "USER") String role) {

        if (userRepository.findFirstByEmailIgnoreCase(email).isPresent()) {
            return "redirect:/register?emailError=true";
        }

        if (userRepository.findByUsername(username).isEmpty()) {

            com.techline.spareparts.entity.AppUser newUser = com.techline.spareparts.entity.AppUser.builder()
                    .username(username)
                    .password(passwordEncoder.encode(password))
                    .role("ROLE_" + role)
                    .firstName(firstName)
                    .lastName(lastName)
                    .email(email)
                    .address(address)
                    .contactNumber(contactNumber)
                    .build();

            userRepository.save(newUser);

            com.techline.spareparts.entity.Customer existingCustomer = customerRepository.findFirstByEmail(email).orElse(null);
            if (existingCustomer == null) {
                com.techline.spareparts.entity.Customer newCustomer = com.techline.spareparts.entity.Customer.builder()
                        .name(firstName + " " + lastName)
                        .email(email)
                        .phone(contactNumber)
                        .address(address)
                        .build();
                
                customerRepository.save(newCustomer);
            }

            return "redirect:/login?registered=true";
        }
        return "redirect:/register?error=true";
    }
}
