package br.com.oscar.sistemacentral.service;

import br.com.oscar.sistemacentral.dto.request.UsuarioCadastroRequest;
import br.com.oscar.sistemacentral.dto.response.UsuarioResponse;
import br.com.oscar.sistemacentral.entity.Usuario;
import br.com.oscar.sistemacentral.exception.LoginJaCadastradoException;
import br.com.oscar.sistemacentral.repository.UsuarioRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

// @Service marca a classe como o "cérebro" das regras de negócio ligadas ao cadastro e gerenciamento de usuários
@Service
public class UsuarioService {
    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    // O Spring injeta automaticamente o repositório (acesso ao banco) e o BCrypt (PasswordEncoder)
    public UsuarioService(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // Recebe os dados validados do cadastro, aplica as regras de segurança e salva o novo usuário no banco
    public UsuarioResponse cadastrarUsuario(UsuarioCadastroRequest usuario){
        // Checa no banco se já existe alguém usando esse login (.isPresent() retorna true se o Optional vier cheio)
        // Se já existir, interrompe tudo na hora lançando a exceção personalizada
        if(usuarioRepository.findByLogin(usuario.getLogin()).isPresent()){
            throw new LoginJaCadastradoException("Usuario já Cadastrado!");
        }

        // Cria a entidade que vai virar uma linha na tabela "usuarios"
        Usuario usuario1 = new Usuario();
        usuario1.setLogin(usuario.getLogin());
        // Passa a senha pura pelo BCrypt antes de guardar, garantindo que só o hash criptografado vá pro banco
        usuario1.setSenhaHash(passwordEncoder.encode(usuario.getSenha()));

        // Salva no banco e pega de volta o objeto já preenchido com o ID gerado automaticamente e a data de criação
        Usuario usuarioSalvo = usuarioRepository.save(usuario1);

        // Monta o pacote de resposta seguro (sem devolver a senha nem o hash) para o Controller enviar ao app
        UsuarioResponse usuarioResponse = new UsuarioResponse(usuarioSalvo.getId(),
                usuarioSalvo.getLogin(), usuarioSalvo.isAtivo());
        return  usuarioResponse;
    }

}