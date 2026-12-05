package br.com.oscar.sistemacentral.repository;

import br.com.oscar.sistemacentral.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

// Camada que conversa direto com a tabela "usuarios" no banco de dados
// Herdando de JpaRepository<Usuario, Long>, o Spring já entrega prontos os comandos básicos (salvar, buscar por ID, deletar, etc.)
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

        // Derived Query: o Spring lê o nome do método e gera o SQL "SELECT * FROM usuarios WHERE login = ?" sozinho
        // Usado tanto no login (pra achar o usuário e conferir a senha) quanto no cadastro (pra checar se o login já existe)
        // Retorna Optional pra evitar NullPointerException caso ninguém esteja cadastrado com esse login ainda
        Optional<Usuario> findByLogin(String login);
}