package com.example.museu_API.dto;

import java.time.Instant;
import java.util.Map;
import java.util.UUID;

public record InteracaoResponseDTO(

        UUID id,
        String sessionId,
        String type,
        String screen,
        Instant timestamp,
        Map<String, Object> details

) {}