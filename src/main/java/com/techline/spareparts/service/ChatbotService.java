package com.techline.spareparts.service;

import com.techline.spareparts.entity.Category;
import com.techline.spareparts.entity.Product;
import com.techline.spareparts.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Hybrid chatbot service — combines database product lookups with
 * Google Gemini AI for general computer hardware knowledge.
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class ChatbotService {

    private final ProductService productService;
    private final CategoryService categoryService;
    private final ProductRepository productRepository;
    private final GeminiApiService geminiApiService;

    // ---- Keyword lists for intent detection ----
    private static final List<String> GREETINGS = List.of(
            "hi", "hello", "hey", "good morning", "good afternoon",
            "good evening", "howdy", "sup", "what's up", "greetings"
    );

    private static final List<String> PRICE_KEYWORDS = List.of(
            "price", "cost", "how much", "pricing", "rate", "cheap", "expensive", "afford"
    );

    private static final List<String> SPEC_KEYWORDS = List.of(
            "spec", "specification", "performance", "benchmark", "details",
            "feature", "info", "information", "describe", "description",
            "review", "good", "worth"
    );

    private static final List<String> STOCK_KEYWORDS = List.of(
            "stock", "available", "availability", "in stock", "out of stock", "have"
    );

    private static final List<String> CATEGORY_KEYWORDS = List.of(
            "category", "categories", "types", "kind", "what do you sell",
            "what do you have", "products", "parts", "components", "list"
    );

    private static final List<String> HELP_KEYWORDS = List.of(
            "help", "assist", "support", "what can you do", "commands", "options"
    );

    /**
     * Process a user message and return a chatbot response.
     */
    public String getResponse(String userMessage) {
        if (userMessage == null || userMessage.isBlank()) {
            return "Please type a message so I can help you! 😊";
        }

        String msg = userMessage.trim().toLowerCase();

        // 1. Check for greetings
        if (isGreeting(msg)) {
            return "👋 Hello! I'm **TechBot**, your TechLine parts expert!\n\n" +
                   "I can help you with:\n" +
                   "• 💰 Product prices\n" +
                   "• ⚡ Specs & performance info\n" +
                   "• 📦 Stock availability\n" +
                   "• 📋 Category browsing\n" +
                   "• 🧠 General PC hardware advice\n\n" +
                   "What would you like to know?";
        }

        // 2. Check for help request
        if (containsAny(msg, HELP_KEYWORDS)) {
            return "🤖 **TechBot Help**\n\n" +
                   "Here's what I can do:\n" +
                   "• Ask about **prices**: _\"price of RTX 4070\"_\n" +
                   "• Ask about **specs**: _\"specs of i7 processor\"_\n" +
                   "• Check **stock**: _\"is DDR5 RAM in stock?\"_\n" +
                   "• Browse **categories**: _\"show categories\"_\n" +
                   "• **General advice**: _\"DDR4 vs DDR5?\"_\n" +
                   "• **Recommendations**: _\"best GPU for gaming\"_\n\n" +
                   "Just type your question naturally!";
        }

        // 3. Check for category browsing
        if (containsAny(msg, CATEGORY_KEYWORDS) && !containsProductTerms(msg)) {
            return handleCategoryQuery();
        }

        // 4. Check for product-specific queries (price / specs / stock)
        boolean isPrice = containsAny(msg, PRICE_KEYWORDS);
        boolean isSpec = containsAny(msg, SPEC_KEYWORDS);
        boolean isStock = containsAny(msg, STOCK_KEYWORDS);

        if (isPrice || isSpec || isStock) {
            List<Product> found = searchProducts(msg);
            if (!found.isEmpty()) {
                if (isPrice) return formatPriceResponse(found);
                if (isStock) return formatStockResponse(found);
                return formatSpecResponse(found);
            }
            // Products not found in DB — ask Gemini with context
            return geminiApiService.ask(
                    "A customer at TechLine Computers (Sri Lanka) asks: \"" + userMessage + "\". " +
                    "We don't currently have this specific product in our database. " +
                    "Provide general information and suggest they check back or contact the store."
            );
        }

        // 5. Try a general product search — maybe user just typed a product name
        List<Product> generalSearch = searchProducts(msg);
        if (!generalSearch.isEmpty()) {
            return formatGeneralProductResponse(generalSearch);
        }

        // 6. Fallback to Gemini AI for general knowledge
        log.info("Forwarding to Gemini AI: {}", userMessage);
        return geminiApiService.ask(userMessage);
    }

    // ---- Intent Detection Helpers ----

    private boolean isGreeting(String msg) {
        for (String g : GREETINGS) {
            if (msg.equals(g) || msg.startsWith(g + " ") || msg.startsWith(g + "!") || msg.startsWith(g + ",")) {
                return true;
            }
        }
        return false;
    }

    private boolean containsAny(String msg, List<String> keywords) {
        return keywords.stream().anyMatch(msg::contains);
    }

    private boolean containsProductTerms(String msg) {
        // Check if the message mentions a specific product from our DB
        List<Product> allProducts = productService.findAll();
        return allProducts.stream().anyMatch(p ->
                msg.contains(p.getName().toLowerCase()) ||
                msg.contains(p.getCode().toLowerCase())
        );
    }

    // ---- Product Search ----

    private List<Product> searchProducts(String msg) {
        // Remove common filler words to get better search terms
        String cleaned = msg.replaceAll(
                "\\b(price|cost|how|much|is|the|of|for|a|an|what|show|me|tell|about|spec|" +
                "specification|performance|stock|available|availability|in|do|you|have|can|i|get|" +
                "buy|purchase|details|info|information|please|thanks|thank)\\b", ""
        ).trim().replaceAll("\\s+", " ");

        if (cleaned.isBlank()) return List.of();

        // Search using the existing repository method
        List<Product> results = productRepository.searchByNameCodeOrSpecs(cleaned);

        // If no results, try searching by individual words
        if (results.isEmpty()) {
            String[] words = cleaned.split("\\s+");
            for (String word : words) {
                if (word.length() >= 3) { // Skip very short words
                    results = productRepository.searchByNameCodeOrSpecs(word);
                    if (!results.isEmpty()) break;
                }
            }
        }

        // Limit to top 5 results
        return results.stream().limit(5).collect(Collectors.toList());
    }

    // ---- Response Formatters ----

    private String handleCategoryQuery() {
        List<Category> categories = categoryService.findAll();
        if (categories.isEmpty()) {
            return "📋 No categories are set up yet. Please check back soon!";
        }

        StringBuilder sb = new StringBuilder("📋 **Our Product Categories:**\n\n");
        for (Category cat : categories) {
            sb.append("• **").append(cat.getName()).append("**");
            if (cat.getDescription() != null && !cat.getDescription().isBlank()) {
                sb.append(" — ").append(cat.getDescription());
            }
            sb.append("\n");
        }
        sb.append("\nAsk me about any category or product for more details!");
        return sb.toString();
    }

    private String formatPriceResponse(List<Product> products) {
        StringBuilder sb = new StringBuilder("💰 **Price Information:**\n\n");
        for (Product p : products) {
            sb.append("• **").append(p.getName()).append("**\n");
            sb.append("  Code: ").append(p.getCode()).append("\n");
            sb.append("  Price: **Rs. ").append(p.getUnitPrice()).append("**\n");
            sb.append("  Status: ").append(p.getQuantityInStock() > 0 ? "✅ In Stock" : "❌ Out of Stock").append("\n\n");
        }
        return sb.toString().trim();
    }

    private String formatSpecResponse(List<Product> products) {
        StringBuilder sb = new StringBuilder("⚡ **Product Details:**\n\n");
        for (Product p : products) {
            sb.append("🔧 **").append(p.getName()).append("** (").append(p.getCode()).append(")\n");
            if (p.getDescription() != null && !p.getDescription().isBlank()) {
                sb.append("📝 ").append(p.getDescription()).append("\n");
            }
            if (p.getSpecifications() != null && !p.getSpecifications().isBlank()) {
                sb.append("📊 Specs: ").append(p.getSpecifications()).append("\n");
            }
            sb.append("💰 Price: **Rs. ").append(p.getUnitPrice()).append("**\n");
            if (p.getWarrantyMonths() != null && p.getWarrantyMonths() > 0) {
                sb.append("🛡️ Warranty: ").append(p.getWarrantyMonths()).append(" months\n");
            }
            sb.append("\n");
        }
        return sb.toString().trim();
    }

    private String formatStockResponse(List<Product> products) {
        StringBuilder sb = new StringBuilder("📦 **Stock Availability:**\n\n");
        for (Product p : products) {
            String status = p.getQuantityInStock() > 0
                    ? "✅ In Stock (" + p.getQuantityInStock() + " units)"
                    : "❌ Out of Stock";
            sb.append("• **").append(p.getName()).append("** — ").append(status).append("\n");
        }
        return sb.toString().trim();
    }

    private String formatGeneralProductResponse(List<Product> products) {
        StringBuilder sb = new StringBuilder("🔍 **Here's what I found:**\n\n");
        for (Product p : products) {
            sb.append("• **").append(p.getName()).append("** (").append(p.getCode()).append(")\n");
            sb.append("  💰 Rs. ").append(p.getUnitPrice());
            sb.append(" | ").append(p.getQuantityInStock() > 0 ? "✅ In Stock" : "❌ Out of Stock").append("\n");
        }
        sb.append("\nAsk me for **price**, **specs**, or **stock** details on any product!");
        return sb.toString();
    }
}
