package com.techline.spareparts.controller;

import com.techline.spareparts.service.ChatbotService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/**
 * REST Controller for the TechBot chatbot feature.
 * Accessible to all users (authenticated or not).
 */
@RestController
@RequestMapping("/api/chatbot")
@RequiredArgsConstructor
public class ChatbotController {

    private final ChatbotService chatbotService;

    @PostMapping
    public ResponseEntity<Map<String, String>> chat(@RequestBody Map<String, String> request) {
        String userMessage = request.getOrDefault("message", "");
        String reply = chatbotService.getResponse(userMessage);
        return ResponseEntity.ok(Map.of("reply", reply));
    }
}
