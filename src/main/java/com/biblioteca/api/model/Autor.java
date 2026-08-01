package com.biblioteca.api.model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Entidade Autor.
 *
 * @Entity avisa o JPA/Hibernate que esta classe representa uma tabela do banco.
 * @Table permite escolher o nome da tabela (aqui, "autores"); se eu não usasse
 * essa anotação, o Hibernate criaria a tabela com o nome da classe.
 */
@Entity
@Table(name = "autores")
public class Autor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 120)
    private String nome;

    @Column(length = 60)
    private String nacionalidade;

    /**
     * Lado "um" do relacionamento um-para-muitos.
     * mappedBy = "autor" diz que quem realmente controla a coluna de chave
     * estrangeira no banco é o campo "autor" lá na classe Livro — este lado
     * (Autor) é apenas o lado inverso, "espelhado", e não gera nenhuma coluna
     * na tabela autores.
     *
     * cascade = CascadeType.ALL: se eu salvar/remover um Autor, a operação é
     * propagada para os Livros associados (ex.: apagar o autor apaga seus livros).
     *
     * fetch = FetchType.LAZY é o padrão para coleções (@OneToMany) e foi deixado
     * explícito aqui de propósito: os livros só são carregados do banco quando
     * eu efetivamente chamo autor.getLivros(), evitando trazer dados que talvez
     * eu nem precise.
     */
    @OneToMany(mappedBy = "autor", cascade = CascadeType.ALL, fetch = FetchType.LAZY, orphanRemoval = true)
    private List<Livro> livros = new ArrayList<>();

    public Autor() {
    }

    public Autor(String nome, String nacionalidade) {
        this.nome = nome;
        this.nacionalidade = nacionalidade;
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

    public String getNacionalidade() {
        return nacionalidade;
    }

    public void setNacionalidade(String nacionalidade) {
        this.nacionalidade = nacionalidade;
    }

    public List<Livro> getLivros() {
        return livros;
    }
}
