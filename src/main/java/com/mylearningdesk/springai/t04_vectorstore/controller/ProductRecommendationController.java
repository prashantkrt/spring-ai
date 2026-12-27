package com.mylearningdesk.springai.t04_vectorstore.controller;

import com.mylearningdesk.springai.t04_vectorstore.service.ProductRecommendationService;
import org.springframework.ai.document.Document;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/product-recommendation")
public class ProductRecommendationController {

    @Autowired
    private ProductRecommendationService productRecommendationService;

    // Method to recommend similar products based on user input
    @PostMapping("/get/recommendation")
    public ResponseEntity<List<Document>> recommendProducts(@RequestParam(name = "text", required = true) String text) {

        if (text == null || text.isBlank()) {
            return ResponseEntity.badRequest().build();
        }
        List<Document> documents = productRecommendationService.recommendProducts(text);

        if (documents == null || documents.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(documents);
    }
}
