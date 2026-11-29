package com.example.museu_API.Repository;

import com.example.museu_API.Entity.Interacao;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface InteracaoRepository extends JpaRepository<Interacao, UUID> {

    List<Interacao> findBySessionId(String sessionId);

    List<Interacao> findByType(String type);

    void deleteAllBySessionId(String sessionId);

}
