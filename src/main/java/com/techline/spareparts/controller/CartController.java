package com.techline.spareparts.controller;

import com.techline.spareparts.entity.Customer;
import com.techline.spareparts.entity.Product;
import com.techline.spareparts.entity.Sale;
import com.techline.spareparts.model.Cart;
import com.techline.spareparts.model.CartItem;
import com.techline.spareparts.repository.CustomerRepository;
import com.techline.spareparts.service.ProductService;
import com.techline.spareparts.service.SaleService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;
import java.security.Principal;
import com.techline.spareparts.repository.UserRepository;
import com.techline.spareparts.entity.AppUser;
import com.techline.spareparts.service.EmailService;

@Controller
@RequestMapping("/cart")
@RequiredArgsConstructor
public class CartController {

    private final ProductService productService;
    private final SaleService saleService;
    private final CustomerRepository customerRepository;
    private final UserRepository userRepository;
    private final EmailService emailService;

    private Cart getCart(HttpSession session) {
        Cart cart = (Cart) session.getAttribute("cart");
        if (cart == null) {
            cart = new Cart();
            session.setAttribute("cart", cart);
        }
        return cart;
    }

    @PostMapping("/add")
    public String addToCart(@RequestParam Long productId, HttpSession session, Principal principal) {
        if (principal == null) {
            return "redirect:/login";
        }

        Product product = productService.findById(productId);

        if (product != null && product.getQuantityInStock() > 0) {
            Cart cart = getCart(session);
            cart.addItem(new CartItem(product, 1));
        }

        return "redirect:/store?added=true";
    }

    @PostMapping("/remove")
    public String removeFromCart(@RequestParam Long productId, HttpSession session) {
        Cart cart = getCart(session);
        cart.removeItem(productId);
        return "redirect:/cart";
    }

    @GetMapping
    public String viewCart(Model model, HttpSession session) {
        Cart cart = getCart(session);
        model.addAttribute("cart", cart);
        return "sales/cart";
    }

    @GetMapping("/checkout")
    public String checkoutSelection(HttpSession session, Principal principal, Model model) {
        Cart cart = getCart(session);
        if (cart.getItems().isEmpty()) {
            return "redirect:/cart?error=empty";
        }

        Customer purchasingCustomer = null;
        if (principal != null) {
            AppUser appUser = userRepository.findByUsername(principal.getName()).orElse(null);
            if (appUser != null && appUser.getEmail() != null) {
                purchasingCustomer = customerRepository.findFirstByEmail(appUser.getEmail()).orElse(null);
            }
        }
        
        if (purchasingCustomer == null) {
            purchasingCustomer = customerRepository.findAll().stream()
                    .filter(c -> "Online Shopper".equals(c.getName()))
                    .findFirst()
                    .orElseGet(() -> {
                        Customer newCust = new Customer();
                        newCust.setName("Online Shopper");
                        newCust.setEmail("online@techline.com");
                        return customerRepository.save(newCust);
                    });
        }
        
        model.addAttribute("cart", cart);
        model.addAttribute("customer", purchasingCustomer);
        
        return "checkout";
    }

    @PostMapping("/pay")
    public String pay(HttpSession session, Principal principal, 
                      @RequestParam(required=false, defaultValue="Store pickup") String delivery,
                      @RequestParam(required=false, defaultValue="Pay Online") String pay) {
        Cart cart = getCart(session);

        if (cart.getItems().isEmpty()) {
            return "redirect:/cart?error=empty";
        }

        Customer purchasingCustomer = null;
        if (principal != null) {
            AppUser appUser = userRepository.findByUsername(principal.getName()).orElse(null);
            if (appUser != null && appUser.getEmail() != null) {
                purchasingCustomer = customerRepository.findFirstByEmail(appUser.getEmail()).orElse(null);
            }
        }

        if (purchasingCustomer == null) {
            purchasingCustomer = customerRepository.findAll().stream()
                    .filter(c -> "Online Shopper".equals(c.getName()))
                    .findFirst()
                    .orElseGet(() -> {
                        Customer newCust = new Customer();
                        newCust.setName("Online Shopper");
                        newCust.setEmail("online@techline.com");
                        return customerRepository.save(newCust);
                    });
        }

        List<SaleService.CartItemDto> dtos = cart.getItems().stream()
                .map(item -> new SaleService.CartItemDto(item.getProduct().getId(), item.getQuantity()))
                .toList();

        try {
            Sale sale = saleService.createSale(purchasingCustomer, dtos, delivery, pay);
            
            if (sale.getCustomer().getEmail() != null && !sale.getCustomer().getEmail().equals("online@techline.com")) {
                emailService.sendOrderConfirmation(sale);
            }

            session.removeAttribute("cart");
            return "redirect:/order/success/" + sale.getId();

        } catch (Exception e) {
            return "redirect:/cart?error=stock";
        }
    }
}
