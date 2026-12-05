package br.com.oscar.sistemacentral.dto.response;

// DTO padrão que "embrulha" as respostas da API pro app Android sempre receber um JSON com a mesma cara (sucesso, mensagem e dados)
public class ApiResponse {
    private boolean sucesso;
    private String mensagem;
    // Usa 'Object' (o tipo mais genérico do Java) pra caber qualquer coisa aqui dentro: um filme, uma lista, ou até null
    private Object dados;

    public ApiResponse(boolean sucesso, String mensagem, Object dados) {
        this.sucesso = sucesso;
        this.mensagem = mensagem;
        this.dados = dados;
    }

    // Só tem getters (sem setters) porque esse objeto nasce pronto no servidor só pra ser lido e transformado em JSON na saída
    // No padrão Java, getter de variável boolean começa com "is" em vez de "get"
    public boolean isSucesso() {
        return sucesso;
    }

    public String getMensagem() {
        return mensagem;
    }

    public Object getDados() {
        return dados;
    }
}