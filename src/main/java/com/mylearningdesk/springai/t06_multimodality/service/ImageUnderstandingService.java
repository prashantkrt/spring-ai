package com.mylearningdesk.springai.t06_multimodality.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.ai.content.Media;
import org.springframework.ai.embedding.EmbeddingModel;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.stereotype.Service;
import org.springframework.util.MimeType;
import org.springframework.util.MimeTypeUtils;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.function.Consumer;

@Service
public class ImageUnderstandingService {

    @Autowired
    @Qualifier("multimodalityChatClient")
    private ChatClient chatClient;

    public String describeImage(MultipartFile image) {
        return chatClient.prompt()
                .system("You are an AI assistant that describes images in detail.")
                .user(userSpec -> {
                    userSpec.text("Describe this image in detail. Explain what is visible in it.");
                    userSpec.media(MimeTypeUtils.IMAGE_JPEG, image.getResource());
                })
                .call()
                .content();
//        try {
//            String contentType = image.getContentType();
//           if(contentType == null) {
//                throw new IllegalArgumentException("Uploaded file is not an image");
//            }
//            Media media = new Media(
//                    MimeType.valueOf(contentType),
//                    new ByteArrayResource(image.getBytes())
//            );
//            return chatClient.prompt()
//                    .user(new Consumer<ChatClient.PromptUserSpec>() {
//                        @Override
//                        public void accept(ChatClient.PromptUserSpec userSpec) {
//                            userSpec.text("Describe this image in detail.");
//                            userSpec.media(media);
//                        }
//                    })
//                    .call()
//                    .content();

              // or using lambda expression
//            return chatClient.prompt()
//                    .system("You are an AI assistant that describes images in detail.")
//                    .user(userSpec -> {
//                        userSpec.text("Describe this image in detail. Explain what is visible in it.");
//                        userSpec.media(media);
//                    })
//                    .call()
//                    .content();

//        } catch (IOException exception) {
//            throw new RuntimeException("Unable to read uploaded image", exception);
//        }

    }

    public String describeImage(MultipartFile image, String query) {

        String contentType = image.getContentType();
        if (contentType == null || !contentType.startsWith("image/")) {
            throw new IllegalArgumentException("Uploaded file is not an image");
        }

        try {
            Media media = new Media(
                    MimeType.valueOf(contentType),
                    new ByteArrayResource(image.getBytes())
            );

            Consumer<ChatClient.PromptUserSpec> consumer =
                    new Consumer<ChatClient.PromptUserSpec>() {
                        @Override
                        public void accept(ChatClient.PromptUserSpec userSpec) {
                            userSpec.text(query);
                            userSpec.media(media);
                        }
                    };

            return chatClient.prompt()
                    .system("You are an AI assistant that describes images in detail.")
                    .user(consumer)
                    .call()
                    .content();

        } catch (IOException exception) {
            throw new RuntimeException("Unable to read uploaded image", exception);
        }
    }
}

