package com.example.museu_API.Service;

import com.example.museu_API.Entity.Interacao;
import com.example.museu_API.Repository.InteracaoRepository;
import com.example.museu_API.dto.InteracaoRequestDTO;
import com.example.museu_API.dto.InteracaoResponseDTO;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class InteracaoService {


    private final InteracaoRepository interacaoRepository;

    public InteracaoResponseDTO registrar(InteracaoRequestDTO dto) {

        Interacao interacao = Interacao.builder()
                .sessionId(dto.sessionId())
                .type(dto.type())
                .screen(dto.screen())
                .details(dto.details())
                .timestamp(Instant.now())
                .build();

        Interacao salva = interacaoRepository.save(interacao);

        return converterParaDTO(salva);
    }

    public List<InteracaoResponseDTO> listarTodas() {

        return interacaoRepository.findAll()
                .stream()
                .map(this::converterParaDTO)
                .toList();
    }

    public InteracaoResponseDTO buscarPorId(UUID id) {

        Interacao interacao = interacaoRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Interação não encontrada"));

        return converterParaDTO(interacao);
    }

    public List<InteracaoResponseDTO> buscarPorSessao(String sessionId) {

        return interacaoRepository.findBySessionId(sessionId)
                .stream()
                .map(this::converterParaDTO)
                .toList();
    }

    public List<InteracaoResponseDTO> buscarPorTipo(String type) {

        return interacaoRepository.findByType(type)
                .stream()
                .map(this::converterParaDTO)
                .toList();
    }

    @Transactional
    public void limparPorSessao(String sessionId) {
        interacaoRepository.deleteAllBySessionId(sessionId);
    }

    private InteracaoResponseDTO converterParaDTO(Interacao interacao) {

        return new InteracaoResponseDTO(
                interacao.getId(),
                interacao.getSessionId(),
                interacao.getType(),
                interacao.getScreen(),
                interacao.getTimestamp(),
                interacao.getDetails()
        );
    }
}
