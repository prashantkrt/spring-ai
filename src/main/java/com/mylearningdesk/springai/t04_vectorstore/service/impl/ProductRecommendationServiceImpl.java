package com.mylearningdesk.springai.t04_vectorstore.service.impl;

import com.mylearningdesk.springai.t04_vectorstore.service.ProductRecommendationService;
import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ProductRecommendationServiceImpl implements ProductRecommendationService {

    @Autowired
    @Qualifier("simpleVectorStore")
    private VectorStore vectorStore;

    @Override
    public List<Document> recommendProducts(String query) {
       return vectorStore.similaritySearch(query);
    }
}
