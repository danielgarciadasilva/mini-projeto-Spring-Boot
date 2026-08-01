package com.biblioteca.api.model;

import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;

/**
 * Entidade Categoria (ex.: "Ficção", "Tecnologia", "História").
 * Participa de um relacionamento muitos-para-muitos com Livro: uma categoria
 * pode ter vários livros e um livro pode pertencer a várias categorias.
 */
@Entity
@Table(name = "categorias")
public class Categoria {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 60)
    private String nome;

    // Lado inverso do @ManyToMany: quem é "dono" da relação é o campo
    // "categorias" na classe Livro, que declara a tabela de junção com @JoinTable.
    @ManyToMany(mappedBy = "categorias")
    private Set<Livro> livros = new HashSet<>();

    public Categoria() {
    }

    public Categoria(String nome) {
        this.nome = nome;
    }

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Set<Livro> getLivros() {
        return livros;
    }
}
