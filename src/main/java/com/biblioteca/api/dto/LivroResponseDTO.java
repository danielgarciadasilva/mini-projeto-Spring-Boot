package com.biblioteca.api.dto;

import java.math.BigDecimal;
import java.util.List;

public class LivroResponseDTO {

    private Long id;
    private String titulo;
    private BigDecimal preco;
    private String nomeAutor;
    private List<String> categorias;

    public LivroResponseDTO(Long id, String titulo, BigDecimal preco, String nomeAutor, List<String> categorias) {
        this.id = id;
        this.titulo = titulo;
        this.preco = preco;
        this.nomeAutor = nomeAutor;
        this.categorias = categorias;
    }

    public Long getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public BigDecimal getPreco() {
        return preco;
    }

    public String getNomeAutor() {
        return nomeAutor;
    }

    public List<String> getCategorias() {
        return categorias;
    }
}
