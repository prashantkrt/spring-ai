package com.mylearningdesk.springai.t04_vectorstore.t03_redisdatastore.config;

import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.ai.vectorstore.redis.RedisVectorStore;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import redis.clients.jedis.JedisPooled;

@Configuration
public class RedisConfig {


    @Value("${spring.data.redis.host}")
    private String redisHost;

    @Value("${spring.data.redis.port}")
    private int redisPort;

    @Value("${spring.data.redis.username:default}")
    private String redisUsername;

    @Value("${spring.data.redis.password:}")
    private String redisPassword;

    @Value("${spring.ai.vectorstore.redis.index-name:spring-ai-index}")
    private String indexName;

    @Value("${spring.ai.vectorstore.redis.prefix:}")
    private String prefix;

    // Creates a pooled Redis client using Jedis.
    // Similar to how JdbcTemplate manages PostgreSQL connections,
    // JedisPooled manages and reuses Redis connections.
    //    @Bean
    //    public JedisPooled jedisPooled() {
    //        String redisHost = "localhost";
    //        int redisPort = 6379;
    //        return new JedisPooled(redisHost, redisPort);
    //    }
    @Bean
    public JedisPooled jedisPooled() {
        return new JedisPooled(
                redisHost,
                redisPort,
                redisUsername,
                redisPassword
        );
    }

    @Bean(name = "redisVectorStore")
    public VectorStore redisVectorStore(@Qualifier("openAiEmbeddingModel")EmbeddingModel embeddingModel) {
      return RedisVectorStore.builder(jedisPooled(),embeddingModel)
                 .indexName(indexName)
                .prefix(prefix)
                .initializeSchema(true).build();
    }
}


