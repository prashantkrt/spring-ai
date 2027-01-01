package com.mylearningdesk.springai.t06_multimodality.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.ai.image.Image;
import org.springframework.ai.image.ImagePrompt;
import org.springframework.ai.image.ImageResponse;
import org.springframework.ai.openai.OpenAiImageModel;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import java.util.Base64;

@Service
public class MultimodalityService {

    @Autowired
    @Qualifier("multimodalityChatClient")
    private ChatClient chatClient;

    @Autowired
    @Qualifier("vectorStore") //pgVectorStore
    private VectorStore vectorStore;

    @Autowired
    @Qualifier("multimodalityOpenAiEmbeddingModel")
    private EmbeddingModel embeddingModel;

    @Autowired
    private OpenAiImageModel openAiImageModel;

    public byte[] generateImage(String description) {
//        ImagePrompt imagePrompt = ImagePrompt.builder()
//                .prompt(describeImage)
//                .size("1024x1024")
//                .build();

        ImagePrompt imagePrompt = new ImagePrompt(description);
        ImageResponse imageResponse = openAiImageModel.call(imagePrompt);
        Image image = imageResponse.getResult().getOutput();
        return Base64.getDecoder().decode(image.getB64Json());
    }

}
