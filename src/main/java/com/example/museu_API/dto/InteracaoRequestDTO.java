package com.example.museu_API.dto;


import jakarta.validation.constraints.NotBlank;

import java.util.Map;

public record InteracaoRequestDTO(

        @NotBlank(message = "O ID da sessão é obrigatório")
        String sessionId,

        @NotBlank(message = "O tipo do evento é obrigatório")
        String type,

        @NotBlank(message = "A tela é obrigatória")
        String screen,

        Map<String, Object> details

) {}
