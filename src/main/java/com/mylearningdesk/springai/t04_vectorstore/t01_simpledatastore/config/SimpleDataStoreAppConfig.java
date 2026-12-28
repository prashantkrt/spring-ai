package com.mylearningdesk.springai.t04_vectorstore.t01_simpledatastore.config;

import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.ai.vectorstore.SimpleVectorStore;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SimpleDataStoreAppConfig {

    //don't need any additional database dependency like PostgreSQL or Redis.
    @Bean(name = "simpleVectorStore")
    public VectorStore getVectorStore(@Qualifier("openAiEmbeddingModel")EmbeddingModel embeddingModel) {
        return SimpleVectorStore.builder(embeddingModel).build();
    }
    //SimpleVectorStore is an in-memory Vector Store.
    //That means it stores embeddings and documents in your application's RAM.
    //- Temporary data: Yes, by default.
    //- Permanent storage: No, not by default.
    //- Application restart: Data is lost unless you explicitly save and reload the store using its supported persistence mechanism.
}
