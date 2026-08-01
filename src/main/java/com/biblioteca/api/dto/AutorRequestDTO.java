package com.biblioteca.api.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * DTO usado para RECEBER dados de criação/atualização de um Autor.
 * Note que ele não tem "id" nem a lista de livros: o cliente da API não
 * deveria poder mandar um id (quem gera é o banco) nem precisa saber nada
 * sobre a estrutura interna de "livros" só para cadastrar um autor.
 *
 * As anotações de Bean Validation (@NotBlank, @Size) descrevem regras que
 * são checadas automaticamente pelo Spring quando o DTO é anotado com
 * @Valid no Controller, antes mesmo do método do Controller ser executado.
 */
public class AutorRequestDTO {

    @NotBlank(message = "O nome do autor é obrigatório")
    @Size(max = 120, message = "O nome deve ter no máximo 120 caracteres")
    private String nome;

    @Size(max = 60, message = "A nacionalidade deve ter no máximo 60 caracteres")
    private String nacionalidade;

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
}
