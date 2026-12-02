package br.com.oscar.sistemacentral.dto.request;

public class LoginRequest {
    private String login;
    private String senha;

    public LoginRequest() {
    }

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
