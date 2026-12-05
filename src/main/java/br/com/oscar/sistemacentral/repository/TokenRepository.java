package br.com.oscar.sistemacentral.repository;

import br.com.oscar.sistemacentral.entity.Token;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

// Camada que conversa direto com a tabela "tokens" no banco de dados
// Só de herdar de JpaRepository<Token, Long>, o Spring já cria sozinho métodos como save(), findById() e delete()
public interface TokenRepository extends JpaRepository<Token, Long> {

    // Derived Query: o Spring lê o nome desse método em inglês e monta o SQL sozinho por baixo dos panos!
    // Tradução do comando: "Busque o primeiro token (findFirst) onde o valor e o usuarioId batem (ByValorAndUsuarioId),
    // ordenando do mais recente pro mais antigo (OrderByIdDesc)" — garante que ele pegue sempre o último token gerado pro usuário.
    // O Optional funciona como uma "caixinha segura": evita NullPointerException caso o token não exista no banco.
    Optional<Token> findFirstByValorAndUsuarioIdOrderByIdDesc(Integer valor, Long usuarioId);
}