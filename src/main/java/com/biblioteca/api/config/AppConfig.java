package com.biblioteca.api.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.logging.Logger;

/**
 * Exemplo de criação MANUAL de um bean com @Bean dentro de uma classe
 * @Configuration. Uso isso quando quero registrar como bean um objeto que
 * eu não escrevi (então não posso simplesmente anotar a classe dele com
 * @Component) — aqui, um logger simples de requisições, só para ilustrar
 * o mecanismo. Na prática, a grande maioria dos beans do projeto (Services,
 * Repositories, Controllers) é criada automaticamente pelo @ComponentScan;
 * @Bean fica reservado para casos como este, ou para configurar objetos de
 * bibliotecas externas.
 *
 * @Value("${app.biblioteca.nome-sistema}") demonstra como injetar, dentro
 * de um bean, um valor lido do application.properties em vez de deixá-lo
 * "hardcoded" no código — o que facilita mudar esse valor por ambiente
 * (dev, teste, produção) sem recompilar nada.
 */
@Configuration
public class AppConfig {

    @Value("${app.biblioteca.nome-sistema}")
    private String nomeSistema;

    @Bean
    public Logger requisicaoLogger() {
        return Logger.getLogger(nomeSistema);
    }
}
