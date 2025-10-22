package com.multiflow.backend.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;

/**
 * DTO para resposta de inicialização de processo.
 * 
 * Contém o ID da instância do processo criada.
 */
@Schema(description = "Resposta após iniciar um processo")
public class IniciarProcessoResponse {

    @Schema(description = "ID único da instância do processo criada", example = "3c4a5b6c-7d8e-9f0a-1b2c-3d4e5f6a7b8c")
    @JsonProperty("processInstanceId")
    private String processInstanceId;

    // Construtores
    public IniciarProcessoResponse() {
    }

    public IniciarProcessoResponse(String processInstanceId) {
        this.processInstanceId = processInstanceId;
    }

    // Getters e Setters
    public String getProcessInstanceId() {
        return processInstanceId;
    }

    public void setProcessInstanceId(String processInstanceId) {
        this.processInstanceId = processInstanceId;
    }

    @Override
    public String toString() {
        return "IniciarProcessoResponse{" +
                "processInstanceId='" + processInstanceId + '\'' +
                '}';
    }
}

