package com.mylearningdesk.springai.t02_ollama.service.impl;

import com.mylearningdesk.springai.t02_ollama.service.OllamaService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.memory.MessageWindowChatMemory;
import org.springframework.ai.chat.metadata.Usage;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.chat.model.Generation;
import org.springframework.ai.ollama.OllamaChatModel;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class OllamaServiceImpl implements OllamaService {

    Logger logger = LoggerFactory.getLogger(OllamaServiceImpl.class);

    private final ChatClient chatClient;

    public OllamaServiceImpl(@Qualifier("ollamaChatModel") OllamaChatModel ollamaChatModel) {
        // Create in-memory chat memory with a maximum of 50 messages
        ChatMemory chatMemory = MessageWindowChatMemory.builder()
                .maxMessages(50)
                .build();
        this.chatClient = ChatClient.create(ollamaChatModel) //Returns a ChatClient
                .mutate() // Returns a ChatClient.Builder to customize the existing ChatClient
                .defaultAdvisors(MessageChatMemoryAdvisor.builder(chatMemory).build())
                .build();
    }

    @Override
    public String getResponseWithMetadata(String prompt) {

        ChatResponse chatResponse = chatClient.prompt(prompt)
                .call()
                .chatResponse();

        // 1. Model information
        String model = chatResponse.getMetadata().getModel();
        logger.info("Model: {}", model);

        // 2. Token usage
        Usage usage = chatResponse.getMetadata().getUsage();

        if (usage != null) {
            logger.info("Prompt tokens: {}", usage.getPromptTokens());
            logger.info("Completion tokens: {}", usage.getCompletionTokens());
            logger.info("Total tokens: {}", usage.getTotalTokens());
        } else {
            logger.info("Token usage information is not available");
        }

        // 3. Get first Generation
        Generation generation = chatResponse.getResult();

        String response = generation.getOutput().getText();
        logger.info("Response: {}", response);

        // 4. Generation metadata
        logger.info("Finish reason: {}", generation.getMetadata().getFinishReason());

        // 5. Ollama response timing information
        logger.info("Response metadata: {}", chatResponse.getMetadata());

        // Return generated response
        return response;
    }

}
