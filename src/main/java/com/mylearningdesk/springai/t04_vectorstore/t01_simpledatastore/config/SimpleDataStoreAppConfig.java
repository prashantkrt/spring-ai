package com.mylearningdesk.springai.t04_vectorstore.t01_simpledatastore.config;

import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.ai.vectorstore.SimpleVectorStore;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SimpleDataStoreAppConfig {

    @Bean(name = "simpleVectorStore")
    public VectorStore getVectorStore(@Qualifier("openAiEmbeddingModel")EmbeddingModel embeddingModel) {
        return SimpleVectorStore.builder(embeddingModel).build();
    }
}
