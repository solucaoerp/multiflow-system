package com.multiflow.backend.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import java.util.HashMap;
import java.util.Map;

/**
 * DTO para requisição de completar uma tarefa.
 * 
 * Contém um mapa genérico de variáveis que serão passadas ao processo
 * quando a tarefa for completada.
 * 
 * Exemplos de uso:
 * - Ao completar "Preparar Envio": {"listaAprovadoresCpf": ["111.111.111-11", "222.222.222-22"]}
 * - Ao completar "Aprovar Item": {"aprovado": true, "comentario": "Aprovado"}
 */
@Schema(description = "Requisição para completar uma tarefa com variáveis do processo")
public class CompletarTarefaRequest {

    @Schema(
        description = "Mapa de variáveis a serem passadas ao processo. " +
                "Para 'Preparar Envio', deve conter 'listaAprovadoresCpf' (array de CPFs). " +
                "Para 'Aprovar Item', pode conter 'aprovado' (boolean) e 'comentario' (string).",
        example = "{\"listaAprovadoresCpf\": [\"111.111.111-11\", \"222.222.222-22\"]}"
    )
    @JsonProperty("variaveis")
    private Map<String, Object> variaveis;

    // Construtores
    public CompletarTarefaRequest() {
        this.variaveis = new HashMap<>();
    }

    public CompletarTarefaRequest(Map<String, Object> variaveis) {
        this.variaveis = variaveis != null ? variaveis : new HashMap<>();
    }

    // Getters e Setters
    public Map<String, Object> getVariaveis() {
        return variaveis;
    }

    public void setVariaveis(Map<String, Object> variaveis) {
        this.variaveis = variaveis;
    }

    @Override
    public String toString() {
        return "CompletarTarefaRequest{" +
                "variaveis=" + variaveis +
                '}';
    }
}

