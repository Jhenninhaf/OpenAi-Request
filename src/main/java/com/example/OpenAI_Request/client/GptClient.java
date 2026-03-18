package com.example.OpenAI_Request.client;

public interface GptClient {
    String requestChatCompletionContent(String systemPrompt, String userPrompt);
}