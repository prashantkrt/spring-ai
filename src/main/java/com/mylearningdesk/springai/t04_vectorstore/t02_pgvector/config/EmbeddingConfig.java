package com.mylearningdesk.springai.t04_vectorstore.t02_pgvector.config;

import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.ai.openai.OpenAiEmbeddingModel;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

@Configuration
public class EmbeddingConfig {

    @Bean
    @Primary
    public EmbeddingModel primaryEmbeddingModel(
            OpenAiEmbeddingModel openAiEmbeddingModel) {

        // We have two EmbeddingModel beans configured in our project:
        // 1. ollamaEmbeddingModel
        // 2. openAiEmbeddingModel
        //
        // Since both beans implement EmbeddingModel, Spring cannot
        // decide which one to inject while creating the PGVectorStore.
        //
        // @Primary tells Spring to prefer OpenAIEmbeddingModel
        // whenever a single EmbeddingModel bean is required.
        //
        // This is needed because PGVectorStore requires one EmbeddingModel
        // to generate vector embeddings for storing and searching documents.
        //
        // OllamaEmbeddingModel remains available and can still be used
        // explicitly wherever required using @Qualifier.

        return openAiEmbeddingModel;
    }
}