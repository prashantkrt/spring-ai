package com.mylearningdesk.springai.service.impl;

import com.mylearningdesk.springai.service.EmbeddingService;
import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.ai.embedding.EmbeddingRequest;
import org.springframework.ai.embedding.EmbeddingResponse;
import org.springframework.ai.openai.OpenAiEmbeddingOptions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;


@Component
public class EmbeddingServiceImpl implements EmbeddingService {

    @Autowired
    @Qualifier("openAiEmbeddingModel")
    private EmbeddingModel embeddingModel;

    // Simple method to get embeddings for a single input string
    @Override
    public float[] getEmbeddings(String input) {
        return embeddingModel.embed(input);
    }

    /// sample:
    /// {
    ///     "input": "How are you?, I love Java programming, What is Spring Boot?",
    ///     "model": "text-embedding-3-small",
    ///     "dimensions": 2
    /// }
    @Override
    public float[] getEmbeddings(String input, String model, Integer dimensions) {
        OpenAiEmbeddingOptions options = OpenAiEmbeddingOptions.builder()
                .model(model)
                .dimensions(dimensions)
                .build();

        // Split the input string by commas and trim each element
        List<String> listOfInput = Arrays.stream(input.split(","))
                .map(String::trim)
                .toList();
        EmbeddingRequest request = new EmbeddingRequest(listOfInput, options);
        EmbeddingResponse response = embeddingModel.call(request);
        return response.getResult().getOutput();
    }

    @Override
    public double calculateSimilarity(float[] embedding1, float[] embedding2) {
        return 0;
    }
}
