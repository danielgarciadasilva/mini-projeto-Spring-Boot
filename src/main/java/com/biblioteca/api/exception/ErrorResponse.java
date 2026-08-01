package com.biblioteca.api.exception;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Formato padrão de erro devolvido pela API. Ter um "shape" único de erro
 * facilita muito a vida de quem consome a API (front-end, Bruno, outro
 * serviço): não importa qual exceção aconteceu, o corpo da resposta de
 * erro sempre tem os mesmos campos.
 */
public class ErrorResponse {

    private LocalDateTime timestamp;
    private int status;
    private String erro;
    private List<String> mensagens;

    public ErrorResponse(int status, String erro, List<String> mensagens) {
        this.timestamp = LocalDateTime.now();
        this.status = status;
        this.erro = erro;
        this.mensagens = mensagens;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public int getStatus() {
        return status;
    }

    public String getErro() {
        return erro;
    }

    public List<String> getMensagens() {
        return mensagens;
    }
}
