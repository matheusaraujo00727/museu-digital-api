package com.example.museu_API;


import com.example.museu_API.Entity.Interacao;
import com.example.museu_API.Repository.InteracaoRepository;
import com.example.museu_API.Service.InteracaoService;
import com.example.museu_API.dto.InteracaoRequestDTO;
import com.example.museu_API.dto.InteracaoResponseDTO;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Map;
import java.util.Optional;
import java.util.UUID;

import static org.mockito.Mockito.*;
import static org.mockito.ArgumentMatchers.any;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class InteracaoServiceTest {

    @Mock
    private InteracaoRepository interacaoRepository;

    @InjectMocks
    private InteracaoService interacaoService;

    // TESTE 1: Registrar uma interação com sucesso
    @Test
    void deveRegistrarInteracaoComSucesso() {

        // Arrange: prepara os dados do teste
        String sessionId = "sessao-teste-123";
        String type = "CONTENT_OPEN";
        String screen = "periodo";
        Map<String, Object> details = Map.of(
                "contentId", "conteudo-01"
        );

        InteracaoRequestDTO request = new InteracaoRequestDTO(
                sessionId,
                type,
                screen,
                details
        );

        UUID idGerado = UUID.randomUUID();

        // Simula o comportamento do banco ao salvar
        when(interacaoRepository.save(any(Interacao.class)))
                .thenAnswer(invocation -> {
                    Interacao interacao = invocation.getArgument(0);
                    interacao.setId(idGerado);
                    return interacao;
                });

        // Act: executa o método que será testado
        InteracaoResponseDTO response =
                interacaoService.registrar(request);

        // Assert: verifica os resultados
        assertNotNull(response);
        assertEquals(idGerado, response.id());
        assertEquals(sessionId, response.sessionId());
        assertEquals(type, response.type());
        assertEquals(screen, response.screen());
        assertEquals(details, response.details());
        assertNotNull(response.timestamp());

        // Verifica se o repositório foi chamado uma vez
        ArgumentCaptor<Interacao> captor =
                ArgumentCaptor.forClass(Interacao.class);

        verify(interacaoRepository, times(1))
                .save(captor.capture());

        Interacao salva = captor.getValue();

        assertEquals(sessionId, salva.getSessionId());
        assertEquals(type, salva.getType());
        assertEquals(screen, salva.getScreen());
        assertEquals(details, salva.getDetails());
        assertNotNull(salva.getTimestamp());
    }

    // TESTE 2: Buscar uma interação que não existe
    @Test
    void deveLancarExcecaoQuandoInteracaoNaoExistir() {

        // Arrange: prepara um ID inexistente
        UUID idInexistente = UUID.randomUUID();

        when(interacaoRepository.findById(idInexistente))
                .thenReturn(Optional.empty());

        // Act e Assert: verifica se a exceção esperada é lançada
        RuntimeException exception = assertThrows(
                RuntimeException.class,
                () -> interacaoService.buscarPorId(idInexistente)
        );

        assertEquals(
                "Interação não encontrada",
                exception.getMessage()
        );

        verify(interacaoRepository, times(1))
                .findById(idInexistente);
    }
}
