package com.mylearningdesk.springai.t04_vectorstore.t02_pgvector.config;

import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.ai.vectorstore.pgvector.PgVectorStore;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;

@Configuration
public class PGVectorConfig {

    // The PGVectorStore requires a JdbcTemplate to interact with the PostgreSQL database.
    // Spring Boot automatically configures a JdbcTemplate bean when the spring-boot-starter-data-jdbc dependency is included and a DataSource is configured.
    @Bean(name = "myVectorStore")
    public VectorStore vectorStore(JdbcTemplate jdbcTemplate, EmbeddingModel embeddingModel) {
        // Create and configure the PGVectorStore using the provided JdbcTemplate
        return PgVectorStore.builder(jdbcTemplate, embeddingModel).build();
    }
}
