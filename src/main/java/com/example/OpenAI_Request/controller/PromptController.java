package com.example.OpenAI_Request.controller;

import com.example.OpenAI_Request.dto.PromptRequestDTO;
import com.example.OpenAI_Request.dto.PromptResponseDTO;
import com.example.OpenAI_Request.service.PromptService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/prompts")
@RequiredArgsConstructor
public class PromptController {

    private final PromptService service;

    @PostMapping
    public PromptResponseDTO createPromptAndPersistGptResponse(@RequestBody @Valid PromptRequestDTO dto) {
        return service.createPromptAndPersistGptResponse(dto);
    }

    @GetMapping
    public List<PromptResponseDTO> listAllPrompts() {
        return service.listAllPrompts();
    }

    @GetMapping("/{id}")
    public PromptResponseDTO getPromptById(@PathVariable Long id) {
        return service.getPromptById(id);
    }
}