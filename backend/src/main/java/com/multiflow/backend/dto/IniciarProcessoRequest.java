package com.multiflow.backend.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;

/**
 * DTO para requisição de iniciar um novo processo de aprovação.
 * 
 * Contém o CPF do iniciador que será responsável pela tarefa "Preparar Envio".
 */
@Schema(description = "Requisição para iniciar um novo processo de aprovação")
public class IniciarProcessoRequest {

    @Schema(description = "CPF do usuário que iniciará o processo", example = "123.456.789-00", required = true)
    @NotBlank(message = "O CPF do iniciador é obrigatório")
    @JsonProperty("iniciadorCpf")
    private String iniciadorCpf;

    // Construtores
    public IniciarProcessoRequest() {
    }

    public IniciarProcessoRequest(String iniciadorCpf) {
        this.iniciadorCpf = iniciadorCpf;
    }

    // Getters e Setters
    public String getIniciadorCpf() {
        return iniciadorCpf;
    }

    public void setIniciadorCpf(String iniciadorCpf) {
        this.iniciadorCpf = iniciadorCpf;
    }

    @Override
    public String toString() {
        return "IniciarProcessoRequest{" +
                "iniciadorCpf='" + iniciadorCpf + '\'' +
                '}';
    }
}

