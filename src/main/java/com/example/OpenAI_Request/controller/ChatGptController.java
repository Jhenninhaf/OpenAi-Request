package com.example.OpenAI_Request.controller;

import com.example.OpenAI_Request.dto.ChatGptRequest;
import com.example.OpenAI_Request.dto.ChatGptResponse;
import com.example.OpenAI_Request.service.ChatGptService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/chatgpt")
@RequiredArgsConstructor
public class ChatGptController {

    private final ChatGptService service;

    @PostMapping("/ask")
    public ChatGptResponse ask(@RequestBody @Valid ChatGptRequest request) {
        return service.askChatGpt(request);
    }
}