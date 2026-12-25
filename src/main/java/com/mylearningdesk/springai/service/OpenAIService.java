package com.mylearningdesk.springai.service;

public interface OpenAIService {
    public String getResponseFromOpenAI(String prompt);
    public String getResponseFromChatClient(String prompt);
    public String getResponseWithMetadata(String prompt);
}
