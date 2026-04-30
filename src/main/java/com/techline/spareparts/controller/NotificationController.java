package com.techline.spareparts.controller;

import com.techline.spareparts.service.NotificationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@Controller
@RequestMapping("/notifications")
@RequiredArgsConstructor
public class NotificationController {

    private final NotificationService notificationService;

    /** Show the notifications page for the logged-in user */
    @GetMapping
    public String listNotifications(Authentication authentication, Model model) {
        if (authentication == null || !authentication.isAuthenticated()) {
            return "redirect:/login";
        }
        String username = authentication.getName();
        model.addAttribute("notifications", notificationService.getNotifications(username));
        model.addAttribute("unreadCount", notificationService.getUnreadCount(username));
        model.addAttribute("title", "Notifications");

        // Determine if user is admin/CSR to decide which layout variant to use
        boolean isAdmin = authentication.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));
        model.addAttribute("isAdmin", isAdmin);

        return "notifications";
    }

    /** Mark a single notification as read and redirect back */
    @PostMapping("/{id}/read")
    public String markAsRead(@PathVariable Long id) {
        notificationService.markAsRead(id);
        return "redirect:/notifications";
    }

    /** Mark all notifications as read and redirect back */
    @PostMapping("/mark-all-read")
    public String markAllAsRead(Authentication authentication) {
        if (authentication != null) {
            notificationService.markAllAsRead(authentication.getName());
        }
        return "redirect:/notifications";
    }

    /** JSON endpoint for AJAX badge updates */
    @GetMapping("/count")
    @ResponseBody
    public ResponseEntity<Map<String, Long>> unreadCount(Authentication authentication) {
        long count = 0;
        if (authentication != null && authentication.isAuthenticated()) {
            count = notificationService.getUnreadCount(authentication.getName());
        }
        return ResponseEntity.ok(Map.of("count", count));
    }
}
