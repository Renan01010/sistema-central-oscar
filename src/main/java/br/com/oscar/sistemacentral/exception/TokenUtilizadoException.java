package br.com.oscar.sistemacentral.exception;

// Exceção personalizada disparada quando o usuário tenta votar usando um token que já foi gasto anteriormente (token = uso único)
public class TokenUtilizadoException extends RuntimeException{
        public TokenUtilizadoException(String mensagem){
            // Repassa o aviso de erro para o RuntimeException guardar e o GlobalExceptionHandler devolver pro app
            super(mensagem);
        }
}