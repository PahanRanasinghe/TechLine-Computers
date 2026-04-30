package com.techline.spareparts.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Service to interact with the Google Gemini AI API.
 * Used by ChatbotService as a fallback for general computer hardware knowledge.
 */
@Service
@Slf4j
public class GeminiApiService {

    @Value("${gemini.api.key}")
    private String apiKey;

    private final RestTemplate restTemplate = new RestTemplate();

    private static final String GEMINI_URL =
            "https://generativelanguage.googleapis.com/v1beta/models/gemini-2.0-flash:generateContent";

    private static final String SYSTEM_PROMPT = """
            You are TechBot, the virtual assistant for TechLine Computers (Pvt) Ltd, \
            a computer spare parts retailer based in Sri Lanka. \
            You help customers with information about computer components including \
            CPUs, GPUs, RAM, motherboards, storage devices, power supplies, cooling solutions, \
            and peripherals. \
            Provide helpful, accurate information about specifications, performance, \
            compatibility, and recommendations. \
            Keep responses concise (under 150 words) and friendly. \
            Use bullet points for lists. \
            If asked about specific prices at TechLine, suggest the user browse the store \
            or ask about a specific product by name. \
            Always be polite and professional. Do not discuss topics unrelated to computers \
            and technology.""";

    /**
     * Send a user message to Gemini and return the AI-generated response.
     *
     * @param userMessage the user's chat message
     * @return AI-generated reply text
     */
    public String ask(String userMessage) {
        try {
            String url = GEMINI_URL + "?key=" + apiKey;

            // Build the JSON request body as a string
            String requestBody = buildRequestJson(userMessage);

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);

            HttpEntity<String> entity = new HttpEntity<>(requestBody, headers);

            ResponseEntity<String> response = restTemplate.postForEntity(url, entity, String.class);

            if (response.getStatusCode().is2xxSuccessful() && response.getBody() != null) {
                return extractTextFromResponse(response.getBody());
            }

            return "I'm having trouble connecting to my knowledge base right now. Please try again in a moment! 🔄";

        } catch (Exception e) {
            log.error("Gemini API call failed: {}", e.getMessage(), e);
            return "I'm temporarily unable to access my extended knowledge base. " +
                   "You can still ask me about products in our store! 🛒";
        }
    }

    private String buildRequestJson(String userMessage) {
        // Escape special characters for JSON
        String escapedSystem = escapeJson(SYSTEM_PROMPT);
        String escapedUser = escapeJson(userMessage);

        return """
                {
                  "system_instruction": {
                    "parts": [{"text": "%s"}]
                  },
                  "contents": [
                    {"parts": [{"text": "%s"}]}
                  ],
                  "generationConfig": {
                    "temperature": 0.7,
                    "maxOutputTokens": 300
                  }
                }
                """.formatted(escapedSystem, escapedUser);
    }

    private String escapeJson(String text) {
        return text
                .replace("\\", "\\\\")
                .replace("\"", "\\\"")
                .replace("\n", "\\n")
                .replace("\r", "\\r")
                .replace("\t", "\\t");
    }

    /**
     * Extract the text content from Gemini's JSON response using regex.
     * This avoids needing Jackson as a dependency.
     */
    private String extractTextFromResponse(String jsonResponse) {
        try {
            // Pattern to find "text": "..." in the response
            // Gemini returns: { "candidates": [{ "content": { "parts": [{ "text": "..." }] } }] }
            Pattern pattern = Pattern.compile("\"text\"\\s*:\\s*\"((?:[^\"\\\\]|\\\\.)*)\"");
            Matcher matcher = pattern.matcher(jsonResponse);

            // Skip the first match if it's from the prompt echo, find the response text
            // The response text is typically the last "text" field in the candidates section
            String lastText = null;
            while (matcher.find()) {
                lastText = matcher.group(1);
            }

            if (lastText != null) {
                // Unescape JSON string
                return lastText
                        .replace("\\n", "\n")
                        .replace("\\r", "\r")
                        .replace("\\t", "\t")
                        .replace("\\\"", "\"")
                        .replace("\\\\", "\\");
            }

            return "I received a response but couldn't process it. Please try rephrasing your question! 🔄";

        } catch (Exception e) {
            log.error("Failed to parse Gemini response: {}", e.getMessage());
            return "I received a response but couldn't process it. Please try again! 🔄";
        }
    }
}
