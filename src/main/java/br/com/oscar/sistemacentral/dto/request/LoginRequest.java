package br.com.oscar.sistemacentral.dto.request;

// DTO (Data Transfer Object): funciona só como um "envelope" para receber o JSON de login que vem do app
public class LoginRequest {
    private String login;
    private String senha;

    // Construtor vazio obrigatório para o Jackson (biblioteca do Spring) conseguir montar esse objeto a partir do JSON
    public LoginRequest() {
    }

    // Getters e Setters padrão: o Spring usa os setters para preencher os campos e o Service usa os getters para ler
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