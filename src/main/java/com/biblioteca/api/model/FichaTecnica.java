package com.biblioteca.api.model;

import jakarta.persistence.*;

/**
 * Entidade FichaTecnica: guarda informações complementares do livro
 * (sinopse, número de páginas, ISBN) em uma tabela separada.
 *
 * Isso ilustra um relacionamento um-para-um (@OneToOne): cada Livro tem
 * exatamente uma FichaTecnica, e cada FichaTecnica pertence a exatamente
 * um Livro. Optei por separar essa informação em outra tabela para não
 * deixar a tabela "livros" muito larga, já que esses dados são opcionais
 * e nem sempre são consultados junto com o livro.
 */
@Entity
@Table(name = "fichas_tecnicas")
public class FichaTecnica {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 2000)
    private String sinopse;

    private Integer numeroPaginas;

    @Column(length = 20)
    private String isbn;

    /**
     * Este é o lado "dono" do relacionamento @OneToOne: é aqui que fica a
     * coluna de chave estrangeira (livro_id) na tabela fichas_tecnicas.
     * @JoinColumn define o nome dessa coluna e unique = true garante, a
     * nível de banco, que nenhum livro tenha mais de uma ficha técnica.
     */
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "livro_id", nullable = false, unique = true)
    private Livro livro;

    public FichaTecnica() {
    }

    public FichaTecnica(String sinopse, Integer numeroPaginas, String isbn) {
        this.sinopse = sinopse;
        this.numeroPaginas = numeroPaginas;
        this.isbn = isbn;
    }

    public Long getId() {
        return id;
    }

    public String getSinopse() {
        return sinopse;
    }

    public void setSinopse(String sinopse) {
        this.sinopse = sinopse;
    }

    public Integer getNumeroPaginas() {
        return numeroPaginas;
    }

    public void setNumeroPaginas(Integer numeroPaginas) {
        this.numeroPaginas = numeroPaginas;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public Livro getLivro() {
        return livro;
    }

    public void setLivro(Livro livro) {
        this.livro = livro;
    }
}
