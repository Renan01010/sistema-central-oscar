package br.com.oscar.sistemacentral.service;

import br.com.oscar.sistemacentral.entity.Token;
import br.com.oscar.sistemacentral.entity.Usuario;
import br.com.oscar.sistemacentral.exception.CredenciaisInvalidasException;
import br.com.oscar.sistemacentral.repository.TokenRepository;
import br.com.oscar.sistemacentral.repository.UsuarioRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.Random;

// @Service marca a classe como o "cérebro" onde moram as regras de negócio da autenticação
@Service
public class AuthService {
    private final UsuarioRepository usuarioRepository;
    private final TokenRepository tokenRepository;
    private final PasswordEncoder passwordEncoder;

    // O Spring injeta automaticamente os dois repositórios (acesso ao banco) e o BCrypt (PasswordEncoder)
    public AuthService(UsuarioRepository usuarioRepository, TokenRepository tokenRepository, PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.tokenRepository = tokenRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // Procura o usuário no banco pelo login; se o Optional voltar vazio, já barra na hora lançando erro 401
    public Usuario buscarUsuarioPorLogin(String login){
         return usuarioRepository.findByLogin(login).orElseThrow(() -> new CredenciaisInvalidasException("Usuario invalido..."));
    }

    // Checa se a conta não foi desativada antes de deixar o cara entrar
    public void validarUsuarioAtivo(Usuario usuario) {
        if (!usuario.isAtivo()) {
            throw new RuntimeException("Usuário está inativo...");
        }
    }

    // Usa o BCrypt para comparar a senha pura que o usuário digitou com o hash embaralhado salvo no banco
    public void validarSenha(Usuario usuario, String senhaInformada){
        if(!passwordEncoder.matches(senhaInformada, usuario.getSenhaHash())){
            throw new CredenciaisInvalidasException("Senha inválida...");
        }
    }

    // Sorteia um número aleatório de 0 a 100 (nextInt(101) exclui o 101), vincula ao usuário e salva no banco
    public Token gerarToken(Usuario usuario){
        Random random = new Random();
        int valor = random.nextInt(101);
        Token token = new Token();
        token.setUsuario(usuario);
        token.setValor(valor);

        return tokenRepository.save(token);
    }

    // Método principal (orquestrador) chamado pelo AuthController: executa o passo a passo na ordem certa
    // Se qualquer validação falhar no meio do caminho, uma exceção interrompe tudo antes de gerar o token
    public Token autenticar(String login, String senha){
        Usuario usuario;
        usuario = buscarUsuarioPorLogin(login);
        validarUsuarioAtivo(usuario);
        validarSenha(usuario, senha);
        return gerarToken(usuario);
    }

}