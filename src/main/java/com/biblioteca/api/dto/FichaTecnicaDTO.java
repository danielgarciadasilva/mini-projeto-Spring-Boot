package com.biblioteca.api.dto;

public class FichaTecnicaDTO {

    private String sinopse;
    private Integer numeroPaginas;
    private String isbn;

    public FichaTecnicaDTO() {
    }

    public FichaTecnicaDTO(String sinopse, Integer numeroPaginas, String isbn) {
        this.sinopse = sinopse;
        this.numeroPaginas = numeroPaginas;
        this.isbn = isbn;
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
}
