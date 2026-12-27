package com.mylearningdesk.springai.t04_vectorstore.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/product-recommendation")
public class ProductRecommendationController {

    // Method to recommend similar products based on user input
    @PostMapping("/get/recommendation")
    public ResponseEntity<String> recommendProducts(@RequestParam(name = "text", required = true) String text) {

        if (text == null || text.isBlank()) {
            return ResponseEntity.badRequest().body("Search text cannot be empty");
        }
        // Implement product recommendation logic here
        String response = "Recommended products based on: " + text;
        if (response.isBlank()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(response);
    }
}
