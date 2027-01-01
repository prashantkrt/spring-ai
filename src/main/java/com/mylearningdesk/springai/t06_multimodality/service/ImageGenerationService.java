package com.mylearningdesk.springai.t06_multimodality.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.ai.image.Image;
import org.springframework.ai.image.ImageOptions;
import org.springframework.ai.image.ImagePrompt;
import org.springframework.ai.image.ImageResponse;
import org.springframework.ai.openai.OpenAiImageModel;
import org.springframework.ai.openai.OpenAiImageOptions;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import java.util.Base64;

@Service
public class ImageGenerationService {

    @Autowired
    @Qualifier("multimodalityChatClient")
    private ChatClient chatClient;

    @Autowired
    private OpenAiImageModel openAiImageModel;

    public byte[] generateImage(String description) {
//        ImagePrompt imagePrompt = ImagePrompt.builder()
//                .prompt(describeImage)
//                .size("1024x1024")
//                .build();
//        ImageOptions imageOptions = OpenAiImageOptions.builder()
//                .model("gpt-image-2")  // Explicitly specify the model here; no need to configure it in application.yml
//                .quality("high")       // Sets the generated image quality to high
//                .width(1024)           // Sets the image width to 1024 pixels
//                .height(1024)          // Sets the image height to 1024 pixels
//                .style("natural")       // Sets the image style to realistic
//                .responseFormat("png")   // Output format: png, jpeg, webp
//                .N(1) // Number of images to generate
//                .build();
        ImageOptions imageOptions = OpenAiImageOptions.builder()
                .model("gpt-image-2")
                .quality("high")
                .width(1024)
                .height(1024)
                .N(1)
                .build();
        ImagePrompt imagePrompt = new ImagePrompt(description, imageOptions);
        ImageResponse imageResponse = openAiImageModel.call(imagePrompt);
        Image image = imageResponse.getResult().getOutput();
        return Base64.getDecoder().decode(image.getB64Json());
    }

}
