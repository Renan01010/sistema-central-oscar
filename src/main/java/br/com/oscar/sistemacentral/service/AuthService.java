package br.com.oscar.sistemacentral.service;

import br.com.oscar.sistemacentral.entity.Token;
import br.com.oscar.sistemacentral.entity.Usuario;
import br.com.oscar.sistemacentral.exception.CredenciaisInvalidasException;
import br.com.oscar.sistemacentral.repository.TokenRepository;
import br.com.oscar.sistemacentral.repository.UsuarioRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.Random;

@Service
public class AuthService {
    private final UsuarioRepository usuarioRepository;
    private final TokenRepository tokenRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthService(UsuarioRepository usuarioRepository, TokenRepository tokenRepository, PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.tokenRepository = tokenRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public Usuario buscarUsuarioPorLogin(String login){
         return usuarioRepository.findByLogin(login).orElseThrow(() -> new CredenciaisInvalidasException("Usuario invalido..."));
    }

    public void validarUsuarioAtivo(Usuario usuario) {
        if (!usuario.isAtivo()) {
            throw new RuntimeException("Usuário está inativo...");
        }
    }

    public void validarSenha(Usuario usuario, String senhaInformada){
        if(!passwordEncoder.matches(senhaInformada, usuario.getSenhaHash())){
            throw new CredenciaisInvalidasException("Senha inválida...");
        }
    }
    public Token gerarToken(Usuario usuario){
        Random random = new Random();
        int valor = random.nextInt(101);
        Token token = new Token();
        token.setUsuario(usuario);
        token.setValor(valor);

        return tokenRepository.save(token);
    }
    public Token autenticar(String login, String senha){
        Usuario usuario;
        usuario = buscarUsuarioPorLogin(login);
        validarUsuarioAtivo(usuario);
        validarSenha(usuario, senha);
        return gerarToken(usuario);
    }

}
