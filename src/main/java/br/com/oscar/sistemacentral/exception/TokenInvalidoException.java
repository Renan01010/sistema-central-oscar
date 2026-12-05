package br.com.oscar.sistemacentral.exception;

// Exceção personalizada disparada na hora de votar quando o token digitado não existe ou não pertence àquele usuário
public class TokenInvalidoException extends  RuntimeException{
    public TokenInvalidoException(String mensagem){
        // Repassa a mensagem de erro para o RuntimeException guardar e o GlobalExceptionHandler devolver pro app
        super(mensagem);
    }
}