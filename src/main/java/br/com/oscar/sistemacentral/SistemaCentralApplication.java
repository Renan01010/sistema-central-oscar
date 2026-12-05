package br.com.oscar.sistemacentral;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// Ponto de partida oficial de todo o servidor (a "chave de ignição" da aplicação)
// @SpringBootApplication junta três anotações essenciais de uma vez:
// 1. Habilita a autoconfiguração do Spring (banco de dados, servidor web Tomcat, segurança, etc.)
// 2. Varre todas as pastas filhas de "br.com.oscar.sistemacentral" procurando seus Controllers, Services, Repositories e Entities para gerenciá-los sozinho
// 3. Marca essa classe como fonte principal de configurações do projeto
@SpringBootApplication
public class SistemaCentralApplication {

	// Método main padrão do Java: é exatamente aqui que a execução começa quando você aperta o "Play" na IDE
	public static void main(String[] args) {
		// Liga o servidor embutido (Tomcat), conecta no banco de dados e deixa todas as rotas da API prontas para receber requisições do app Android
		SpringApplication.run(SistemaCentralApplication.class, args);
	}

}