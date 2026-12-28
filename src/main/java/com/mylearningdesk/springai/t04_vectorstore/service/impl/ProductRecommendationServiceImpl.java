package com.mylearningdesk.springai.t04_vectorstore.service.impl;

import com.mylearningdesk.springai.t04_vectorstore.service.ProductRecommendationService;
import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ProductRecommendationServiceImpl implements ProductRecommendationService {

    @Autowired
    // @Qualifier("simpleVectorStore")
    // @Qualifier("vectorStore") // Default bean name for the auto-configured PGVectorStore
    @Qualifier("redisVectorStore") // Use the RedisVectorStore bean
    private VectorStore vectorStore;

    @Override
    public List<Document> recommendProducts(String query) {
        return vectorStore.similaritySearch(query);
    }

    // how many recommendations we want to return, we can add a parameter for that
    // simply call the similaritySearch method with the query and the topK parameter
    @Override
    public List<Document> recommendProducts(String query, int topK) {
        return vectorStore.similaritySearch(
                SearchRequest.builder().query(query).topK(topK).build()
        );
    }
}
