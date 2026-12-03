package br.com.oscar.sistemacentral.controller;

import br.com.oscar.sistemacentral.dto.request.UsuarioCadastroRequest;
import br.com.oscar.sistemacentral.dto.response.UsuarioResponse;
import br.com.oscar.sistemacentral.service.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {
    public final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }


    @PostMapping("/cadastrar")
    public ResponseEntity<UsuarioResponse> usuario(@RequestBody @Valid UsuarioCadastroRequest request){
        UsuarioResponse response = usuarioService.cadastrarUsuario(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);

    }

}
