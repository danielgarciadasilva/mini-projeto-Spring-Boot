package com.biblioteca.api.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "livros")
public class Livro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 150)
    private String titulo;

    @Column(precision = 8, scale = 2)
    private BigDecimal preco;

    /**
     * Lado "muitos" do relacionamento com Autor. Este é o lado dono da
     * relação: a coluna de chave estrangeira (autor_id) fica aqui, na
     * tabela livros. @JoinColumn nomeia essa coluna.
     *
     * fetch = FetchType.LAZY foi definido explicitamente porque o padrão do
     * JPA para @ManyToOne é EAGER (carregar o autor junto, sempre que um
     * livro é buscado). Deixar tudo EAGER é uma das causas mais comuns do
     * problema de N+1 consultas: ao listar 50 livros, o Hibernate poderia
     * disparar 1 consulta para os livros + 50 consultas extras, uma para
     * cada autor. Com LAZY, o autor só é buscado quando eu chamo
     * livro.getAutor() de fato.
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "autor_id", nullable = false)
    private Autor autor;

    /**
     * Lado dono do relacionamento muitos-para-muitos com Categoria.
     * @JoinTable cria (e nomeia) a tabela de junção livro_categoria, com as
     * colunas livro_id e categoria_id, que não corresponde a nenhuma
     * entidade Java — ela só existe para guardar os pares (livro, categoria).
     */
    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
            name = "livro_categoria",
            joinColumns = @JoinColumn(name = "livro_id"),
            inverseJoinColumns = @JoinColumn(name = "categoria_id")
    )
    private Set<Categoria> categorias = new HashSet<>();

    /**
     * Lado inverso do @OneToOne (quem manda na chave estrangeira é a
     * FichaTecnica, lá no campo "livro"). cascade = ALL e orphanRemoval =
     * true significam: se eu salvar um Livro novo já com a fichaTecnica
     * preenchida, a ficha é salva junto; e se eu desvincular a ficha deste
     * livro (setar fichaTecnica = null), o Hibernate apaga a linha órfã em
     * fichas_tecnicas em vez de deixá-la solta no banco.
     */
    @OneToOne(mappedBy = "livro", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private FichaTecnica fichaTecnica;

    public Livro() {
    }

    public Livro(String titulo, BigDecimal preco, Autor autor) {
        this.titulo = titulo;
        this.preco = preco;
        this.autor = autor;
    }

    public Long getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public BigDecimal getPreco() {
        return preco;
    }

    public void setPreco(BigDecimal preco) {
        this.preco = preco;
    }

    public Autor getAutor() {
        return autor;
    }

    public void setAutor(Autor autor) {
        this.autor = autor;
    }

    public Set<Categoria> getCategorias() {
        return categorias;
    }

    public FichaTecnica getFichaTecnica() {
        return fichaTecnica;
    }

    public void setFichaTecnica(FichaTecnica fichaTecnica) {
        this.fichaTecnica = fichaTecnica;
        if (fichaTecnica != null) {
            fichaTecnica.setLivro(this);
        }
    }
}
