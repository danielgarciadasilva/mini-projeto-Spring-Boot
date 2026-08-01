package com.biblioteca.api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Classe de entrada da aplicação.
 *
 * A anotação @SpringBootApplication é, na verdade, um "combo" de três anotações:
 *  - @Configuration: indica que esta classe também pode declarar beans;
 *  - @EnableAutoConfiguration: liga a autoconfiguração do Spring Boot, que olha
 *    para as dependências no pom.xml (starters) e configura sozinha coisas como
 *    o Tomcat embutido, o DataSource do banco e o Hibernate;
 *  - @ComponentScan: manda o Spring procurar, a partir deste pacote para baixo,
 *    todas as classes anotadas com @Component, @Service, @Repository, @Controller
 *    etc., para registrá-las como beans no contexto da aplicação.
 */
@SpringBootApplication
public class BibliotecaApiApplication {

    public static void main(String[] args) {
        SpringApplication.run(BibliotecaApiApplication.class, args);
    }
}
