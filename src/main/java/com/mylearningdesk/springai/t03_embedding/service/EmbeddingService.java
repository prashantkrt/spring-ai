package com.mylearningdesk.springai.t03_embedding.service;

public interface EmbeddingService {
    public float[] getEmbeddings(String input);
    public float[] getEmbeddings(String input, String model, Integer dimensions);

    public double calculateSimilarity(float[] embedding1, float[] embedding2);
}
