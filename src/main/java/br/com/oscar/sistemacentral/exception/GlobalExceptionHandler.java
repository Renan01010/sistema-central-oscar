package br.com.oscar.sistemacentral.exception;

import br.com.oscar.sistemacentral.dto.response.ApiResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<ApiResponse> tratarErro(RuntimeException ex){
        ApiResponse resposta = new ApiResponse(false, ex.getMessage(), null);

        return ResponseEntity.badRequest().body(resposta);
    }

    @ExceptionHandler(CredenciaisInvalidasException.class)
    public ResponseEntity<ApiResponse> tratarCredenciaisInvalidas(
            CredenciaisInvalidasException ex) {
        ApiResponse resposta = new ApiResponse(false, ex.getMessage(),null);

        return ResponseEntity.status(401).body(resposta);
    }

    @ExceptionHandler(UsuarioJaVotouException.class)
    public ResponseEntity<ApiResponse> tratarUsuarioJaVotou(
            UsuarioJaVotouException ex) {
        ApiResponse resposta = new ApiResponse(false, ex.getMessage(),null);

        return ResponseEntity.badRequest().body(resposta);
    }

    @ExceptionHandler(TokenInvalidoException.class)
    public ResponseEntity<ApiResponse> tratarTokenInvalido(
            TokenInvalidoException ex) {
        ApiResponse resposta = new ApiResponse(false, ex.getMessage(),null);

        return ResponseEntity.badRequest().body(resposta);
    }


    @ExceptionHandler(TokenUtilizadoException.class)
    public ResponseEntity<ApiResponse> tratarTokenUtilizado(
            TokenUtilizadoException ex) {
        ApiResponse resposta = new ApiResponse(false, ex.getMessage(),null);

        return ResponseEntity.badRequest().body(resposta);
    }


}


