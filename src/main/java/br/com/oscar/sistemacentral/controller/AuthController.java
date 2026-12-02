package br.com.oscar.sistemacentral.controller;

import br.com.oscar.sistemacentral.dto.request.LoginRequest;
import br.com.oscar.sistemacentral.dto.response.LoginResponse;
import br.com.oscar.sistemacentral.entity.Token;
import br.com.oscar.sistemacentral.service.AuthService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public LoginResponse login(@RequestBody LoginRequest request){
        Token token;
        token = authService.autenticar(request.getLogin(), request.getSenha());
        LoginResponse responde = new LoginResponse(token.getUsuario().getId(), token.getUsuario().getLogin(),
                token.getValor());

        return responde;
    }

}
