package br.com.oscar.sistemacentral.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

// DTO que recebe os dados do cadastro e já traz as regras de validação embutidas (ativadas pelo @Valid lá no Controller)
public class UsuarioCadastroRequest {
    // Barra se vier nulo, vazio ("") ou só com espaços em branco ("   ")
    @NotBlank
    // Trava o tamanho do texto entre 3 e 50 letras; se fugir disso, devolve essa mensagem de erro
    @Size(min = 3, max = 50, message = "Login deve ter 3 e 50 caracteres")
    private String login;

    @NotBlank
    @Size(min = 8, max = 20, message = "A senha deve ter min 8 max 20 caracteres")
    private String senha;

    public String getLogin() {
        return login;
    }

    public String getSenha() {
        return senha;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }
}