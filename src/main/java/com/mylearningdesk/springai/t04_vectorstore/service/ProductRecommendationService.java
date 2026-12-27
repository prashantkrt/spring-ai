package com.mylearningdesk.springai.t04_vectorstore.service;

import org.springframework.ai.document.Document;

import java.util.List;

public interface ProductRecommendationService {
    List<Document> recommendProducts(String query);
    List<Document> recommendProducts(String query, int topK);
}
