package br.com.oscar.sistemacentral.exception;

import br.com.oscar.sistemacentral.dto.response.ApiResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

// "Escuta" global da API: fica vigiando todos os Controllers e intercepta qualquer erro antes de estourar aquela tela feia de erro 500
@RestControllerAdvice
public class GlobalExceptionHandler {

    // Rede de segurança genérica: captura qualquer RuntimeException que não tenha caído nos métodos específicos abaixo e devolve status 400 (Bad Request)
    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<ApiResponse> tratarErro(RuntimeException ex){
        ApiResponse resposta = new ApiResponse(false, ex.getMessage(), null);

        return ResponseEntity.badRequest().body(resposta);
    }

    // Intercepta erro de login/senha incorretos e devolve status 401 (Unauthorized) usando o nosso JSON padrão (ApiResponse)
    @ExceptionHandler(CredenciaisInvalidasException.class)
    public ResponseEntity<ApiResponse> tratarCredenciaisInvalidas(
            CredenciaisInvalidasException ex) {
        ApiResponse resposta = new ApiResponse(false, ex.getMessage(),null);

        return ResponseEntity.status(401).body(resposta);
    }

    // Os três métodos abaixo capturam os erros específicos da regra de votação e devolvem status 400 com a mensagem exata do motivo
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