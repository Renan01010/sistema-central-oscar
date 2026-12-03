package br.com.oscar.sistemacentral.service;

import br.com.oscar.sistemacentral.dto.request.UsuarioCadastroRequest;
import br.com.oscar.sistemacentral.dto.response.UsuarioResponse;
import br.com.oscar.sistemacentral.entity.Usuario;
import br.com.oscar.sistemacentral.exception.LoginJaCadastradoException;
import br.com.oscar.sistemacentral.repository.UsuarioRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UsuarioService {
    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public UsuarioService(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public UsuarioResponse cadastrarUsuario(UsuarioCadastroRequest usuario){
        if(usuarioRepository.findByLogin(usuario.getLogin()).isPresent()){
            throw new LoginJaCadastradoException("Usuario já Cadastrado!");
        }
        Usuario usuario1 = new Usuario();
        usuario1.setLogin(usuario.getLogin());
        usuario1.setSenhaHash(passwordEncoder.encode(usuario.getSenha()));
        Usuario usuarioSalvo = usuarioRepository.save(usuario1);
        UsuarioResponse usuarioResponse = new UsuarioResponse(usuarioSalvo.getId(),
                usuarioSalvo.getLogin(), usuarioSalvo.isAtivo());
        return  usuarioResponse;
    }

}
