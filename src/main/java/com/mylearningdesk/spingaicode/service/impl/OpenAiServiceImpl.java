package com.mylearningdesk.spingaicode.service.impl;

import com.mylearningdesk.spingaicode.service.OpenAIService;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.ai.openai.OpenAiChatOptions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class OpenAiServiceImpl implements OpenAIService {

    @Autowired
    private OpenAiChatModel openAiChatModel;

    @Override
    public String getResponseFromOpenAI(String prompt) {
        return openAiChatModel.call(prompt);
    }

    @Override
    public String getResponseFromOpenAI(String model, String prompt) {
        Prompt aiPrompt = new Prompt(new UserMessage(prompt),
                OpenAiChatOptions
                        .builder()
                        .model(model)
                        .build());
        
        return openAiChatModel.call(aiPrompt)
                .getResult()
                .getOutput()
                .getText();
    }

}
