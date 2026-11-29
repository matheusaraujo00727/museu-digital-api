package com.example.museu_API.Controller;

import com.example.museu_API.Service.InteracaoService;
import com.example.museu_API.dto.InteracaoRequestDTO;
import com.example.museu_API.dto.InteracaoResponseDTO;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/interacoes")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class InteracaoController {

    private final InteracaoService interacaoService;

    @PostMapping
    public ResponseEntity<InteracaoResponseDTO> registrar(
            @Valid @RequestBody InteracaoRequestDTO dto) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(interacaoService.registrar(dto));
    }

    @GetMapping
    public ResponseEntity<List<InteracaoResponseDTO>> listarTodas() {

        return ResponseEntity.ok(interacaoService.listarTodas());
    }

    @GetMapping("/{id}")
    public ResponseEntity<InteracaoResponseDTO> buscarPorId(
            @PathVariable UUID id) {

        return ResponseEntity.ok(interacaoService.buscarPorId(id));
    }

    @GetMapping("/sessao/{sessionId}")
    public ResponseEntity<List<InteracaoResponseDTO>> buscarPorSessao(
            @PathVariable String sessionId) {

        return ResponseEntity.ok(
                interacaoService.buscarPorSessao(sessionId));
    }

    @DeleteMapping("/sessao/{sessionId}")
    public ResponseEntity<Void> limparPorSessao(
            @PathVariable String sessionId) {

        interacaoService.limparPorSessao(sessionId);

        return ResponseEntity.noContent().build();
    }

    @GetMapping("/tipo/{type}")
    public ResponseEntity<List<InteracaoResponseDTO>> buscarPorTipo(
            @PathVariable String type) {

        return ResponseEntity.ok(
                interacaoService.buscarPorTipo(type));
    }
}
