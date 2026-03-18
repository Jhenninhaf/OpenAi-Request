package com.example.OpenAI_Request.client;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Component;

@Component
public class OpenAiClient implements GptClient {

    private final ChatClient chatClient;

    public OpenAiClient(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }

    @Override
    public String requestChatCompletionContent(String systemPrompt, String userPrompt) {
        String content = chatClient.prompt()
                .system(systemPrompt)
                .user(userPrompt)
                .call()
                .content();

        if (content == null) {
            throw new IllegalStateException("GPT retornou resposta vazia (content null).");
        }

        return content.trim();
    }
}