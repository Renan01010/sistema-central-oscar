package br.com.oscar.sistemacentral.repository;

import br.com.oscar.sistemacentral.entity.Voto;
import org.springframework.data.jpa.repository.JpaRepository;

// Camada que conversa direto com a tabela "votos" no banco de dados
// Herdando de JpaRepository<Voto, Long>, o Spring já entrega prontos os comandos básicos (como o save() na hora de gravar o voto)
public interface VotoRepository extends JpaRepository<Voto, Long> {

    // Derived Query: o Spring lê o nome do método e monta uma consulta otimizada (SELECT COUNT / EXISTS) sozinho
    // Pergunta pro banco: "Já existe alguma linha na tabela votos com esse usuarioId?"
    // Devolve direto true ou false, o que é bem mais leve e rápido do que trazer o objeto inteiro do voto só pra checar se o cara já votou
    boolean existsByUsuarioId(Long usuarioId);
}