package com.biblioteca.api.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.util.List;

public class LivroRequestDTO {

    @NotBlank(message = "O título é obrigatório")
    private String titulo;

    @NotNull(message = "O preço é obrigatório")
    @DecimalMin(value = "0.0", inclusive = true, message = "O preço não pode ser negativo")
    private BigDecimal preco;

    @NotNull(message = "O autor é obrigatório")
    private Long autorId;

    // Lista de ids de categorias já existentes que devem ser vinculadas ao livro
    private List<Long> categoriaIds;

    // Objeto aninhado: se enviado, o Service cria a FichaTecnica junto com o livro.
    // @Valid propaga a validação para dentro do objeto aninhado.
    @Valid
    private FichaTecnicaDTO fichaTecnica;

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

    public Long getAutorId() {
        return autorId;
    }

    public void setAutorId(Long autorId) {
        this.autorId = autorId;
    }

    public List<Long> getCategoriaIds() {
        return categoriaIds;
    }

    public void setCategoriaIds(List<Long> categoriaIds) {
        this.categoriaIds = categoriaIds;
    }

    public FichaTecnicaDTO getFichaTecnica() {
        return fichaTecnica;
    }

    public void setFichaTecnica(FichaTecnicaDTO fichaTecnica) {
        this.fichaTecnica = fichaTecnica;
    }
}
