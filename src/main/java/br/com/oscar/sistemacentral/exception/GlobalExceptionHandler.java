package br.com.oscar.sistemacentral.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<Map<String, Object>> tratarErro(RuntimeException ex){
        Map<String, Object> resposta = new HashMap<>();
        resposta.put("mensagem", ex.getMessage());

        return ResponseEntity.badRequest().body(resposta);
    }

}
