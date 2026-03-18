package com.example.OpenAI_Request.controller;

import com.example.OpenAI_Request.dto.AskRequest;
import com.example.OpenAI_Request.dto.AskResponse;
import com.example.OpenAI_Request.service.AskService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/prompts")
@RequiredArgsConstructor
public class AskController {

    private final AskService service;

    @PostMapping
    public AskResponse createPromptAndPersistGptResponse(@RequestBody @Valid AskRequest dto) {
        return service.createPromptAndPersistGptResponse(dto);
    }

    @GetMapping
    public List<AskResponse> listAllPrompts() {
        return service.listAllPrompts();
    }

    @GetMapping("/{id}")
    public AskResponse getPromptById(@PathVariable Long id) {
        return service.getPromptById(id);
    }
}