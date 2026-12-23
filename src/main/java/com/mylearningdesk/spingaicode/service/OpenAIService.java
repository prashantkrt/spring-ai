package com.mylearningdesk.spingaicode.service;

public interface OpenAIService {
    public String getResponseFromOpenAI(String prompt);
    public String getResponseFromOpenAI(String model, String prompt);
}
