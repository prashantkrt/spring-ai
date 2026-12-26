package com.mylearningdesk.springai.service;

public interface OpenAIService {
    public String getResponseFromOpenAI(String prompt);
    public String getResponseFromChatClient(String prompt);
    public String getResponseWithMetadata(String prompt);


    // PromptTemplate Usage example: Recommend users based on the users need.
    public String getRecommendation(String type, String year, String language);
}
