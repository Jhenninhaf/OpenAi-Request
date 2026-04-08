package com.example.OpenAI_Request.service;

import com.example.OpenAI_Request.client.GptClient;
import com.example.OpenAI_Request.dto.ChatGptRequest;
import com.example.OpenAI_Request.dto.ChatGptResponse;
import tools.jackson.core.JacksonException;
import tools.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ChatGptService {

    private final GptClient gptClient;
    private final ObjectMapper objectMapper;

    private static final String SYSTEM_PROMPT =
            "Você é um assistente útil. Responda APENAS com um objeto JSON válido. " +
            "Não inclua nenhuma outra formatação, texto adicional ou marcação markdown (como ```json). " +
            "O JSON deve ter estritamente o seguinte formato e chaves:\n" +
            "{\n" +
            "  \"resposta\": \"A sua resposta direta para a pergunta\",\n" +
            "  \"motivo_da_resposta\": \"Uma explicação detalhada do porquê dessa resposta\",\n" +
            "  \"pergunta\": \"A pergunta original do usuário\",\n" +
            "  \"data_de_hoje\": \"A data atual no formato YYYY-MM-DD\",\n" +
            "  \"prompt\": \"O prompt ou instrução que você seguiu\"\n" +
            "}";

    public ChatGptResponse askChatGpt(ChatGptRequest request) {
        String jsonResponse = gptClient.requestChatCompletionContent(SYSTEM_PROMPT, request.getPrompt());

        try {
            return objectMapper.readValue(jsonResponse, ChatGptResponse.class);
        } catch (JacksonException e) {
            throw new RuntimeException("Erro ao processar a resposta JSON do ChatGPT", e);
        }
    }
}