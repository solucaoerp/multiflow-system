package com.multiflow.backend.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;

/**
 * DTO para representar uma tarefa do Camunda.
 * 
 * Contém informações básicas sobre uma tarefa: ID, nome e ID da instância do processo.
 */
@Schema(description = "Representa uma tarefa pendente")
public class TarefaDTO {

    @Schema(description = "ID único da tarefa", example = "abc123def456")
    @JsonProperty("taskId")
    private String taskId;

    @Schema(description = "Nome da tarefa", example = "Preparar Envio")
    @JsonProperty("taskName")
    private String taskName;

    @Schema(description = "ID da instância do processo ao qual a tarefa pertence", example = "3c4a5b6c-7d8e-9f0a-1b2c-3d4e5f6a7b8c")
    @JsonProperty("processInstanceId")
    private String processInstanceId;

    // Construtores
    public TarefaDTO() {
    }

    public TarefaDTO(String taskId, String taskName, String processInstanceId) {
        this.taskId = taskId;
        this.taskName = taskName;
        this.processInstanceId = processInstanceId;
    }

    // Getters e Setters
    public String getTaskId() {
        return taskId;
    }

    public void setTaskId(String taskId) {
        this.taskId = taskId;
    }

    public String getTaskName() {
        return taskName;
    }

    public void setTaskName(String taskName) {
        this.taskName = taskName;
    }

    public String getProcessInstanceId() {
        return processInstanceId;
    }

    public void setProcessInstanceId(String processInstanceId) {
        this.processInstanceId = processInstanceId;
    }

    @Override
    public String toString() {
        return "TarefaDTO{" +
                "taskId='" + taskId + '\'' +
                ", taskName='" + taskName + '\'' +
                ", processInstanceId='" + processInstanceId + '\'' +
                '}';
    }
}

