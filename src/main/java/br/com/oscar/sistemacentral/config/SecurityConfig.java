package br.com.oscar.sistemacentral.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

// Avisa o Spring que essa classe guarda configurações importantes que precisam rodar logo que o servidor liga
@Configuration
@EnableWebSecurity
public class SecurityConfig {

    // Disponibiliza o BCrypt pro projeto inteiro poder criptografar e conferir senhas sem salvar texto puro no banco
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    // Configura o "porteiro" da API: define quais rotas são liberadas e quais travas de segurança ficam ligadas
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http)
            throws Exception {

        http
                // Desliga a proteção CSRF (necessário em APIs REST pra não bloquear os POSTs que vêm do app Android)
                .csrf(csrf -> csrf.disable())
                // Desliga aquela telinha padrão feia de login do navegador
                .httpBasic(basic -> basic.disable())
                // Libera geral: permite acessar qualquer rota da API sem precisar estar autenticado no Spring Security
                .authorizeHttpRequests(auth -> auth
                        .anyRequest().permitAll()
                );

        return http.build();
    }
}