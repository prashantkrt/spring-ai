package com.mylearningdesk.springai.t06_multimodality.config;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.ai.ollama.OllamaChatModel;
import org.springframework.ai.openai.OpenAiEmbeddingModel;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MultimodalityConfig {

    @Bean("multimodalityChatClient")
    public ChatClient chatClient(ChatClient.Builder builder) {
        return builder.build();
    }

    @Bean(name = "multimodalityOpenAiEmbeddingModel")
    public EmbeddingModel customEmbeddingModel(OpenAiEmbeddingModel openAiEmbeddingModel) {
        return openAiEmbeddingModel;
    }
    @Bean(name = "multimodalityOllamaChatModel")
    public ChatModel myCustomChatModel(OllamaChatModel ollamaChatModel) {
        return ollamaChatModel;
    }
}
