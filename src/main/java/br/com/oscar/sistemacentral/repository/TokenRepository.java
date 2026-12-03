package br.com.oscar.sistemacentral.repository;

import br.com.oscar.sistemacentral.entity.Token;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface TokenRepository extends JpaRepository<Token, Long> {
    Optional<Token> findFirstByValorAndUsuarioIdOrderByIdDesc(Integer valor, Long usuarioId);
}