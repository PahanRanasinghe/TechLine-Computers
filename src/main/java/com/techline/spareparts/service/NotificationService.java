package com.techline.spareparts.service;

import com.techline.spareparts.entity.AppUser;
import com.techline.spareparts.entity.Notification;
import com.techline.spareparts.repository.NotificationRepository;
import com.techline.spareparts.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class NotificationService {

    private final NotificationRepository notificationRepository;
    private final UserRepository userRepository;

    // ─── Create ──────────────────────────────────────────────────────────────

    /** Send a notification to a specific user by username */
    public void notify(String recipientUsername, String message, String link) {
        Notification n = Notification.builder()
                .recipientUsername(recipientUsername)
                .message(message)
                .link(link)
                .read(false)
                .build();
        notificationRepository.save(n);
    }

    /** Send a notification to ALL users with a given role (e.g. ROLE_ADMIN) */
    public void notifyAllByRole(String role, String message, String link) {
        List<AppUser> users = userRepository.findByRole(role);
        for (AppUser u : users) {
            notify(u.getUsername(), message, link);
        }
    }

    /** Look up the AppUser by email and send them a notification. No-op if not found. */
    public void notifyByEmail(String email, String message, String link) {
        if (email == null || email.isBlank()) return;
        userRepository.findFirstByEmailIgnoreCase(email)
                .ifPresent(u -> notify(u.getUsername(), message, link));
    }

    // ─── Read ────────────────────────────────────────────────────────────────

    public List<Notification> getNotifications(String username) {
        return notificationRepository.findByRecipientUsernameOrderByCreatedAtDesc(username);
    }

    public long getUnreadCount(String username) {
        return notificationRepository.countByRecipientUsernameAndReadFalse(username);
    }

    // ─── Update ──────────────────────────────────────────────────────────────

    @Transactional
    public void markAsRead(Long id) {
        notificationRepository.findById(id).ifPresent(n -> {
            n.setRead(true);
            notificationRepository.save(n);
        });
    }

    @Transactional
    public void markAllAsRead(String username) {
        notificationRepository.markAllAsReadByUsername(username);
    }
}
