package com.mylearningdesk.spingaicode.service.impl;

import com.mylearningdesk.spingaicode.service.OpenAIService;
import org.springframework.ai.openai.OpenAiChatModel;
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
}
