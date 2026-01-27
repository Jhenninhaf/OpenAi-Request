package com.example.OpenAI_Request.service;

import com.example.OpenAI_Request.client.OpenAiClient;
import com.example.OpenAI_Request.domain.PromptEntity;
import com.example.OpenAI_Request.dto.PromptRequestDTO;
import com.example.OpenAI_Request.dto.PromptResponseDTO;
import com.example.OpenAI_Request.repository.PromptRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.NoSuchElementException;

@Service
@RequiredArgsConstructor
public class PromptService {

    private final OpenAiClient openAiClient;
    private final PromptRepository repository;

    public PromptResponseDTO createPromptAndPersistGptResponse(PromptRequestDTO dto) {
        String gptResponseContent = openAiClient.requestChatCompletionContent(dto.getPrompt());

        PromptEntity entityToSave = PromptEntity.builder()
                .prompt(dto.getPrompt())
                .gptResponseJson(gptResponseContent)
                .createdAt(LocalDateTime.now())
                .build();

        PromptEntity savedEntity = repository.save(entityToSave);

        return PromptResponseDTO.builder()
                .id(savedEntity.getId())
                .prompt(savedEntity.getPrompt())
                .gptResponseJson(savedEntity.getGptResponseJson())
                .build();
    }

    public List<PromptResponseDTO> listAllPrompts() {
        return repository.findAll()
                .stream()
                .map(entity -> PromptResponseDTO.builder()
                        .id(entity.getId())
                        .prompt(entity.getPrompt())
                        .gptResponseJson(entity.getGptResponseJson())
                        .build())
                .toList();
    }

    public PromptResponseDTO getPromptById(Long id) {
        PromptEntity entity = repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Prompt não encontrado"));

        return PromptResponseDTO.builder()
                .id(entity.getId())
                .prompt(entity.getPrompt())
                .gptResponseJson(entity.getGptResponseJson())
                .build();
    }
}
