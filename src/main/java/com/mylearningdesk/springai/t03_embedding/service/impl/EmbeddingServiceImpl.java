package com.mylearningdesk.springai.t03_embedding.service.impl;

import com.mylearningdesk.springai.t03_embedding.service.EmbeddingService;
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

    /**
     * Calculates the cosine similarity between two embedding vectors.
     * @param embedding1 First embedding vector
     * @param embedding2 Second embedding vector
     * @return Similarity score between -1 and 1
     * The final result tells you how closely the two embedding vectors point in the same direction:
     * - 1.0 → Same direction
     * - 0.0 → Perpendicular directions
     * - -1.0 → Opposite directions
     */
    @Override
    public double calculateSimilarity(float[] embedding1, float[] embedding2) {

        /*
         * Example 1: Both embedding vectors have the same dimensions.
         *
         * float[] embedding1 = {0.2f, 0.5f, 0.8f};
         * float[] embedding2 = {0.3f, 0.6f, 0.9f};
         *
         * embedding1.length = 3
         * embedding2.length = 3
         *
         * We can calculate the dot product by multiplying the corresponding
         * elements of both vectors and adding the results:
         *
         * (0.2 * 0.3) + (0.5 * 0.6) + (0.8 * 0.9)
         *
         *
         * Example 2: Both embedding vectors have different dimensions.
         *
         * float[] embedding1 = {0.2f, 0.5f, 0.8f};
         * float[] embedding2 = {0.3f, 0.6f};
         *
         * embedding1.length = 3
         * embedding2.length = 2
         *
         * Here, embedding1 has 3 elements, but embedding2 has only 2.
         * There is no corresponding third element in embedding2 to multiply
         * with embedding1[2].
         *
         * Therefore, we cannot calculate the dot product correctly.
         * We must validate that both embedding vectors have the same length
         * before calculating cosine similarity.
         */
        if (embedding1.length != embedding2.length) {
            throw new IllegalArgumentException(
                    "Embedding vectors must have the same dimensions"
            );
        }
        // Step 1: Initialize variables for dot product and vector magnitudes
        double dotProduct = 0.0; //  A.B   = A1*B1 + A2*B2 + ... + An*Bn
        double magnitude1 = 0.0; // ||A|| = sqrt(A1^2 + A2^2 + ... + An^2)
        double magnitude2 = 0.0; // ||B|| = sqrt(B1^2 + B2^2 + ... + Bn^2)

        // Step 2: Iterate through both embedding vectors
        for (int i = 0; i < embedding1.length; i++) {

            // Multiply corresponding values and add them to the dot product
            dotProduct += embedding1[i] * embedding2[i];

            // Calculate the sum of squares for the first vector
            // Math.pow(embedding1[i], 2) is equivalent to embedding1[i] * embedding1[i]
            magnitude1 += embedding1[i] * embedding1[i];

            // Calculate the sum of squares for the second vector
            // Math.pow(embedding2[i], 2) is equivalent to embedding2[i] * embedding2[i]
            magnitude2 += embedding2[i] * embedding2[i];
        }

        // Step 3: Calculate the magnitude (length) of each vector
        magnitude1 = Math.sqrt(magnitude1);
        magnitude2 = Math.sqrt(magnitude2);

        // Step 4: Avoid division by zero if either vector has zero magnitude
        if (magnitude1 == 0.0 || magnitude2 == 0.0) {
            return 0.0;
        }

        // Step 5: Calculate cosine similarity
        // Formula: Dot Product / (Magnitude of Vector 1 * Magnitude of Vector 2)
        return dotProduct / (magnitude1 * magnitude2);
    }
}
