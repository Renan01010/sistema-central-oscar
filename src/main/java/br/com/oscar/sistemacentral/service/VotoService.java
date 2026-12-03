package br.com.oscar.sistemacentral.service;

import br.com.oscar.sistemacentral.entity.Token;
import br.com.oscar.sistemacentral.entity.Usuario;
import br.com.oscar.sistemacentral.entity.Voto;
import br.com.oscar.sistemacentral.exception.UsuarioJaVotouException;
import br.com.oscar.sistemacentral.repository.UsuarioRepository;
import br.com.oscar.sistemacentral.repository.VotoRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
public class VotoService {
    private final VotoRepository votoRepository;
    private final UsuarioRepository usuarioRepository;
    private final TokenService tokenService;

    public VotoService(VotoRepository votoRepository, UsuarioRepository usuarioRepository, TokenService tokenService) {
        this.votoRepository = votoRepository;
        this.usuarioRepository = usuarioRepository;
        this.tokenService = tokenService;
    }

    public void validarUsuarioJaVotou(Long usuarioId){
        if ((votoRepository.existsByUsuarioId(usuarioId))){
            throw new UsuarioJaVotouException("Usuario já realizou o voto");
        }
    }

    public void registrarVoto(Usuario usuario, Token token, String filmeId, String diretorId){
        Voto votar = new Voto();
        votar.setUsuario(usuario);
        votar.setToken(token);
        votar.setFilmeId(filmeId);
        votar.setDiretorId(diretorId);
        votoRepository.save(votar);
    }

    @Transactional
    public void votar(Long usuarioId, Integer valorToken, String filmeId, String diretorId){
        Usuario usuario = usuarioRepository.findById(usuarioId)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));
        Token tokes = tokenService.buscarTokenPorValor(valorToken, usuarioId);
        tokenService.validarProprietario(tokes, usuarioId);
        tokenService.validarTokenNaoUtilizado(tokes);
        validarUsuarioJaVotou(usuarioId);
        registrarVoto(usuario,tokes, filmeId, diretorId);
        tokenService.marcarComoUtilizado(tokes);
    }


}
