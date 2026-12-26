package com.mylearningdesk.springai.service;

public interface EmbeddingService {
    public float[] getEmbeddings(String input);
    public float[] getEmbeddings(String input, String model, Integer dimensions);
}
