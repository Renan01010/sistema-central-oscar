package br.com.oscar.sistemacentral.service;

import br.com.oscar.sistemacentral.entity.Token;
import br.com.oscar.sistemacentral.exception.TokenInvalidoException;
import br.com.oscar.sistemacentral.exception.TokenUtilizadoException;
import br.com.oscar.sistemacentral.repository.TokenRepository;
import org.springframework.stereotype.Service;

@Service
public class TokenService {
    private final TokenRepository tokenRepository;

    public TokenService(TokenRepository tokenRepository) {
        this.tokenRepository = tokenRepository;
    }
    public Token buscarTokenPorValor(Integer valor, Long usuarioId){
        return tokenRepository.findFirstByValorAndUsuarioIdOrderByIdDesc(valor, usuarioId)
                .orElseThrow(() ->
                        new TokenInvalidoException("Token inválido ou não pertence a esse usuário"));
    }

    public void validarProprietario(Token token, Long usuarioId){
        if (!(token.getUsuario().getId().equals(usuarioId))){
            throw new TokenInvalidoException("Token não pertence a este usuário");
        }
    }

    public void validarTokenNaoUtilizado(Token token){
        if(token.getUtilizado()){
            throw new TokenUtilizadoException("Token já utilizado");
        }
    }

    public void marcarComoUtilizado(Token token){
        token.setUtilizado(true);
        tokenRepository.save(token);
    }


}
