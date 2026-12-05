package br.com.oscar.sistemacentral.service;

import br.com.oscar.sistemacentral.entity.Token;
import br.com.oscar.sistemacentral.exception.TokenInvalidoException;
import br.com.oscar.sistemacentral.exception.TokenUtilizadoException;
import br.com.oscar.sistemacentral.repository.TokenRepository;
import org.springframework.stereotype.Service;

// @Service marca a classe como o "cérebro" das regras de negócio ligadas ao ciclo de vida e validação do Token
@Service
public class TokenService {
    private final TokenRepository tokenRepository;

    // O Spring injeta automaticamente o TokenRepository aqui para conversar com a tabela "tokens" no banco
    public TokenService(TokenRepository tokenRepository) {
        this.tokenRepository = tokenRepository;
    }

    // Busca no banco o token mais recente que tenha aquele número exato e pertença àquele usuário
    // Se não achar nada (Optional vazio), já barra lançando TokenInvalidoException
    public Token buscarTokenPorValor(Integer valor, Long usuarioId){
        return tokenRepository.findFirstByValorAndUsuarioIdOrderByIdDesc(valor, usuarioId)
                .orElseThrow(() ->
                        new TokenInvalidoException("Token inválido ou não pertence a esse usuário"));
    }

    // Dupla checagem de segurança: garante que o ID do dono do token bate exatamente com o ID de quem está tentando votar
    public void validarProprietario(Token token, Long usuarioId){
        if (!(token.getUsuario().getId().equals(usuarioId))){
            throw new TokenInvalidoException("Token não pertence a este usuário");
        }
    }

    // Checa a bandeira "utilizado": se já for true, significa que esse código já foi gasto em um voto anterior e não vale mais
    public void validarTokenNaoUtilizado(Token token){
        if(token.getUtilizado()){
            throw new TokenUtilizadoException("Token já utilizado");
        }
    }

    // "Queima" o token logo após o voto ser registrado: muda o status para true e atualiza a linha no banco de dados
    public void marcarComoUtilizado(Token token){
        token.setUtilizado(true);
        tokenRepository.save(token);
    }


}