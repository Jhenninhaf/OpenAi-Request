package com.example.OpenAI_Request.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.time.LocalDate;

@Data
public class ChatGptResponse {
    private String resposta;
    @JsonProperty("motivo_da_resposta")
    private String motivoDaResposta;
    private String pergunta;
    @JsonProperty("data_de_hoje")
    private LocalDate dataDeHoje;
    private String prompt;
}