package br.com.oscar.sistemacentral.service;

import br.com.oscar.sistemacentral.entity.Token;
import br.com.oscar.sistemacentral.entity.Usuario;
import br.com.oscar.sistemacentral.entity.Voto;
import br.com.oscar.sistemacentral.exception.UsuarioJaVotouException;
import br.com.oscar.sistemacentral.repository.UsuarioRepository;
import br.com.oscar.sistemacentral.repository.VotoRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

// @Service marca a classe como o "cérebro" das regras de negócio da votação
@Service
public class VotoService {
    private final VotoRepository votoRepository;
    private final UsuarioRepository usuarioRepository;
    private final TokenService tokenService;

    // O Spring injeta os dois repositórios (votos e usuários) e o TokenService pra reutilizar as validações de token
    public VotoService(VotoRepository votoRepository, UsuarioRepository usuarioRepository, TokenService tokenService) {
        this.votoRepository = votoRepository;
        this.usuarioRepository = usuarioRepository;
        this.tokenService = tokenService;
    }

    // Pergunta pro banco se já existe algum voto desse usuário; se existir, barra na hora com erro
    public void validarUsuarioJaVotou(Long usuarioId){
        if ((votoRepository.existsByUsuarioId(usuarioId))){
            throw new UsuarioJaVotouException("Usuario já realizou o voto");
        }
    }

    // Monta o objeto Voto amarrando usuário, token e as escolhas (filme/diretor) e grava a linha na tabela "votos"
    public void registrarVoto(Usuario usuario, Token token, String filmeId, String diretorId){
        Voto votar = new Voto();
        votar.setUsuario(usuario);
        votar.setToken(token);
        votar.setFilmeId(filmeId);
        votar.setDiretorId(diretorId);
        votoRepository.save(votar);
    }

    // @Transactional funciona como o "tudo ou nada" do banco de dados:
    // Se der algum erro na hora de queimar o token (última linha), ele desfaz o salvamento do voto automaticamente (rollback)
    @Transactional
    public void votar(Long usuarioId, Integer valorToken, String filmeId, String diretorId){
        // 1. Confere se o usuário existe no banco
        Usuario usuario = usuarioRepository.findById(usuarioId)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));
        
        // 2. Busca o token pelo número e já amarra ao ID desse usuário
        Token tokes = tokenService.buscarTokenPorValor(valorToken, usuarioId);
        
        // 3. Passa pelo pente-fino das regras: dono do token, token ainda não gasto e usuário ainda não votou
        tokenService.validarProprietario(tokes, usuarioId);
        tokenService.validarTokenNaoUtilizado(tokes);
        validarUsuarioJaVotou(usuarioId);
        
        // 4. Tudo validado: grava o voto no banco e marca o token como utilizado (true) pra não ser reusado
        registrarVoto(usuario,tokes, filmeId, diretorId);
        tokenService.marcarComoUtilizado(tokes);
    }


}