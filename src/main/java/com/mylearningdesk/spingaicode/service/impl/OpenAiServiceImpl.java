package com.mylearningdesk.spingaicode.service.impl;

import com.mylearningdesk.spingaicode.service.OpenAIService;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class OpenAiServiceImpl implements OpenAIService {

    @Autowired
    private OpenAiChatModel openAiChatModel;

    private ChatClient chatClient;

    public OpenAiServiceImpl(OpenAiChatModel chatModel) {
        chatClient = ChatClient.create(chatModel);
    }

    //- Flow:
    //- Interface: ChatModel
    //- Implementation: OpenAiChatModel
    //- Composition: ChatClient uses ChatModel

    //   we need to use ChatClient.builder() to create an instance of ChatClient.
    // ------------------------------------------------------------------------------
    //-   public OpenAiServiceImpl(ChatClient.Builder chatClientBuilder) {
    //        this.chatClient = chatClientBuilder.build();
    //    }


    @Override
    public String getResponseFromOpenAI(String prompt) {
        return openAiChatModel.call(prompt);
    }


    @Override
    public String getResponseFromChatClient(String prompt) {
        return chatClient.prompt(prompt)
                .call()
                .content();
    }
}
