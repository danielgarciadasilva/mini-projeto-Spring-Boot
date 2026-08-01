package com.biblioteca.api.exception;

/**
 * Exceção própria, "de negócio", usada sempre que eu busco algo pelo id
 * e não encontro. Estender RuntimeException (não Exception) faz dela uma
 * exceção "unchecked": não sou obrigado a colocar throws nem try/catch em
 * todo lugar que a usa, ela só precisa ser tratada em algum ponto central
 * — que é exatamente o papel do GlobalExceptionHandler.
 */
public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException(String mensagem) {
        super(mensagem);
    }
}
