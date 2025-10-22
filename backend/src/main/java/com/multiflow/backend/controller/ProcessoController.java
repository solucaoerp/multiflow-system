package com.multiflow.backend.controller;

import com.multiflow.backend.dto.CompletarTarefaRequest;
import com.multiflow.backend.dto.IniciarProcessoRequest;
import com.multiflow.backend.dto.IniciarProcessoResponse;
import com.multiflow.backend.dto.TarefaDTO;
import com.multiflow.backend.service.MultiFlowService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controller REST para o MultiFlow.
 * 
 * Expõe a API REST para interação com o processo de aprovação multi-instância.
 * Todos os endpoints usam o prefixo: /multiflow/api/v1
 * 
 * Endpoints disponíveis:
 * - POST /processo/iniciar: Inicia uma nova instância do processo
 * - GET /tarefas/cpf/{cpf}: Lista tarefas pendentes de um CPF
 * - POST /tarefas/{taskId}/completar: Completa uma tarefa específica
 */
@RestController
@RequestMapping("/multiflow/api/v1")
@Tag(name = "MultiFlow API", description = "API para gerenciamento de processos de aprovação multi-instância")
public class ProcessoController {

    private static final Logger logger = LoggerFactory.getLogger(ProcessoController.class);

    private final MultiFlowService multiFlowService;

    public ProcessoController(MultiFlowService multiFlowService) {
        this.multiFlowService = multiFlowService;
    }

    /**
     * Endpoint 1: Iniciar o Processo
     * 
     * POST /multiflow/api/v1/processo/iniciar
     * 
     * Inicia uma nova instância do processo multiflow_approval.
     * 
     * @param request Corpo da requisição contendo o CPF do iniciador
     * @return Resposta com o ID da instância do processo criada
     */
    @Operation(
        summary = "Iniciar novo processo de aprovação",
        description = "Cria uma nova instância do processo MultiFlow Approval. O processo inicia com a tarefa 'Preparar Envio' " +
                "atribuída ao CPF informado. Após completar esta tarefa, serão criadas tarefas de aprovação paralelas."
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Processo iniciado com sucesso",
            content = @Content(mediaType = "application/json", schema = @Schema(implementation = IniciarProcessoResponse.class))),
        @ApiResponse(responseCode = "400", description = "Requisição inválida"),
        @ApiResponse(responseCode = "500", description = "Erro interno do servidor")
    })
    @PostMapping("/processo/iniciar")
    public ResponseEntity<IniciarProcessoResponse> iniciarProcesso(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                description = "Dados para iniciar o processo",
                required = true,
                content = @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = IniciarProcessoRequest.class),
                    examples = @ExampleObject(
                        name = "Exemplo de Iniciação",
                        value = "{\"iniciadorCpf\": \"123.456.789-00\"}"
                    )
                )
            )
            @Valid @RequestBody IniciarProcessoRequest request) {
        
        logger.info("Recebida requisição para iniciar processo: {}", request);
        
        try {
            String processInstanceId = multiFlowService.iniciarProcesso(request.getIniciadorCpf());
            IniciarProcessoResponse response = new IniciarProcessoResponse(processInstanceId);
            
            logger.info("Processo iniciado com sucesso: {}", response);
            
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
            
        } catch (Exception e) {
            logger.error("Erro ao iniciar processo", e);
            throw new RuntimeException("Erro ao iniciar processo: " + e.getMessage(), e);
        }
    }

    /**
     * Endpoint 2: Consultar Tarefas Pendentes por CPF
     * 
     * GET /multiflow/api/v1/tarefas/cpf/{cpf}
     * 
     * Consulta todas as tarefas ativas atribuídas a um CPF específico.
     * 
     * @param cpf CPF do usuário (variável de rota)
     * @return Lista de tarefas pendentes
     */
    @Operation(
        summary = "Listar tarefas pendentes por CPF",
        description = "Retorna todas as tarefas ativas (pendentes) atribuídas a um CPF específico. " +
                "Pode incluir tarefas 'Preparar Envio' ou 'Aprovar Item'."
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Lista de tarefas retornada com sucesso",
            content = @Content(mediaType = "application/json", schema = @Schema(implementation = TarefaDTO.class))),
        @ApiResponse(responseCode = "500", description = "Erro interno do servidor")
    })
    @GetMapping("/tarefas/cpf/{cpf}")
    public ResponseEntity<List<TarefaDTO>> listarTarefasPorCpf(
            @Parameter(description = "CPF do usuário para consultar tarefas", example = "123.456.789-00", required = true)
            @PathVariable String cpf) {
        
        logger.info("Recebida requisição para listar tarefas do CPF: {}", cpf);
        
        try {
            List<TarefaDTO> tarefas = multiFlowService.listarTarefasPorCpf(cpf);
            
            logger.info("Retornando {} tarefa(s) para o CPF: {}", tarefas.size(), cpf);
            
            return ResponseEntity.ok(tarefas);
            
        } catch (Exception e) {
            logger.error("Erro ao listar tarefas para o CPF: {}", cpf, e);
            throw new RuntimeException("Erro ao listar tarefas: " + e.getMessage(), e);
        }
    }

    /**
     * Endpoint 3: Completar uma Tarefa (Avançar no Fluxo)
     * 
     * POST /multiflow/api/v1/tarefas/{taskId}/completar
     * 
     * Completa uma tarefa específica, passando variáveis ao processo.
     * 
     * Lógica de Negócio:
     * - Ao completar "Preparar Envio": deve enviar {"variaveis": {"listaAprovadoresCpf": [...]}}
     * - Ao completar "Aprovar Item": pode enviar {"variaveis": {"aprovado": true, ...}}
     * 
     * @param taskId ID da tarefa (variável de rota)
     * @param request Corpo da requisição contendo as variáveis do processo
     * @return HTTP 204 (No Content) em caso de sucesso
     */
    @Operation(
        summary = "Completar uma tarefa",
        description = "Completa uma tarefa específica e avança o fluxo do processo. " +
                "**Ao completar 'Preparar Envio':** Deve informar a lista de CPFs dos aprovadores no campo 'listaAprovadoresCpf'. " +
                "**Ao completar 'Aprovar Item':** Pode informar se foi aprovado ou rejeitado e adicionar comentários."
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "204", description = "Tarefa completada com sucesso"),
        @ApiResponse(responseCode = "404", description = "Tarefa não encontrada"),
        @ApiResponse(responseCode = "500", description = "Erro interno do servidor")
    })
    @PostMapping("/tarefas/{taskId}/completar")
    public ResponseEntity<Void> completarTarefa(
            @Parameter(description = "ID da tarefa a ser completada", example = "abc123", required = true)
            @PathVariable String taskId,
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                description = "Variáveis do processo",
                required = true,
                content = @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = CompletarTarefaRequest.class),
                    examples = {
                        @ExampleObject(
                            name = "Completar Preparar Envio",
                            description = "Exemplo para completar a tarefa 'Preparar Envio' e criar tarefas de aprovação",
                            value = "{\"variaveis\": {\"listaAprovadoresCpf\": [\"111.111.111-11\", \"222.222.222-22\", \"333.333.333-33\"]}}"
                        ),
                        @ExampleObject(
                            name = "Aprovar Item",
                            description = "Exemplo para aprovar uma tarefa",
                            value = "{\"variaveis\": {\"aprovado\": true, \"comentario\": \"Aprovado com sucesso!\"}}"
                        ),
                        @ExampleObject(
                            name = "Rejeitar Item",
                            description = "Exemplo para rejeitar uma tarefa",
                            value = "{\"variaveis\": {\"aprovado\": false, \"motivo\": \"Documentação incompleta\"}}"
                        )
                    }
                )
            )
            @RequestBody CompletarTarefaRequest request) {
        
        logger.info("Recebida requisição para completar tarefa ID: {} com variáveis: {}", taskId, request);
        
        try {
            multiFlowService.completarTarefa(taskId, request.getVariaveis());
            
            logger.info("Tarefa completada com sucesso: {}", taskId);
            
            return ResponseEntity.noContent().build();
            
        } catch (IllegalArgumentException e) {
            logger.error("Tarefa não encontrada: {}", taskId, e);
            return ResponseEntity.notFound().build();
            
        } catch (Exception e) {
            logger.error("Erro ao completar tarefa: {}", taskId, e);
            throw new RuntimeException("Erro ao completar tarefa: " + e.getMessage(), e);
        }
    }

    /**
     * Endpoint de Health Check
     * 
     * GET /multiflow/api/v1/health
     * 
     * Verifica se a API está funcionando.
     * 
     * @return Mensagem de status
     */
    @Operation(
        summary = "Health Check",
        description = "Verifica se a API está operacional e respondendo corretamente."
    )
    @ApiResponse(responseCode = "200", description = "API funcionando corretamente")
    @GetMapping("/health")
    public ResponseEntity<String> healthCheck() {
        return ResponseEntity.ok("MultiFlow API está funcionando!");
    }
}

