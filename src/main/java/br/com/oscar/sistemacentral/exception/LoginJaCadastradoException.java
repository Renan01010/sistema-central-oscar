package br.com.oscar.sistemacentral.exception;

// Exceção personalizada disparada na hora do cadastro se o login digitado já existir no banco de dados
public class LoginJaCadastradoException extends RuntimeException{
        public LoginJaCadastradoException(String mensagem){
            // Repassa o aviso de erro para o RuntimeException guardar e o GlobalExceptionHandler devolver pra API
            super(mensagem);
        }
}