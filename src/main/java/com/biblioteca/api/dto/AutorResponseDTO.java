package com.biblioteca.api.dto;

/**
 * DTO usado para DEVOLVER dados de um Autor ao cliente da API.
 * Aqui sim faz sentido incluir o id (o cliente precisa dele para
 * futuras consultas/edições) e a quantidade de livros, mas de propósito
 * NÃO incluí a lista completa de objetos Livro: isso evitaria um
 * relacionamento circular (Livro -> Autor -> Livros -> Autor...) na
 * serialização JSON e evitaria carregar dados que a tela que consome
 * este endpoint provavelmente não precisa.
 */
public class AutorResponseDTO {

    private Long id;
    private String nome;
    private String nacionalidade;
    private int quantidadeLivros;

    public AutorResponseDTO(Long id, String nome, String nacionalidade, int quantidadeLivros) {
        this.id = id;
        this.nome = nome;
        this.nacionalidade = nacionalidade;
        this.quantidadeLivros = quantidadeLivros;
    }

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getNacionalidade() {
        return nacionalidade;
    }

    public int getQuantidadeLivros() {
        return quantidadeLivros;
    }
}
