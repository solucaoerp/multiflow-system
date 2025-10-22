package com.multiflow.backend.service;

import com.multiflow.backend.dto.TarefaDTO;
import com.multiflow.backend.exception.ResourceNotFoundException;
import org.camunda.bpm.engine.RuntimeService;
import org.camunda.bpm.engine.TaskService;
import org.camunda.bpm.engine.runtime.ProcessInstance;
import org.camunda.bpm.engine.task.Task;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Serviço de negócio para o MultiFlow.
 * 
 * Encapsula a lógica de interação com os serviços do Camunda:
 * - RuntimeService: para iniciar instâncias de processo
 * - TaskService: para gerenciar tarefas (consultar e completar)
 */
@Service
public class MultiFlowService {

    private static final Logger logger = LoggerFactory.getLogger(MultiFlowService.class);
    private static final String PROCESS_KEY = "multiflow_approval";

    private final RuntimeService runtimeService;
    private final TaskService taskService;

    public MultiFlowService(RuntimeService runtimeService, TaskService taskService) {
        this.runtimeService = runtimeService;
        this.taskService = taskService;
    }

    /**
     * Inicia uma nova instância do processo MultiFlow Approval.
     * 
     * @param iniciadorCpf CPF do usuário que iniciará o processo (receberá a tarefa "Preparar Envio")
     * @return ID da instância do processo criada
     */
    public String iniciarProcesso(String iniciadorCpf) {
        logger.info("Iniciando processo '{}' para o iniciador CPF: {}", PROCESS_KEY, iniciadorCpf);
        
        // Prepara as variáveis iniciais do processo
        Map<String, Object> variaveis = new HashMap<>();
        variaveis.put("iniciadorCpf", iniciadorCpf);
        
        // Inicia o processo
        ProcessInstance processInstance = runtimeService.startProcessInstanceByKey(PROCESS_KEY, variaveis);
        
        logger.info("Processo iniciado com sucesso. Process Instance ID: {}", processInstance.getId());
        
        return processInstance.getId();
    }

    /**
     * Lista todas as tarefas ativas atribuídas a um CPF específico.
     * 
     * @param cpf CPF do usuário para consultar tarefas
     * @return Lista de tarefas atribuídas ao CPF
     */
    public List<TarefaDTO> listarTarefasPorCpf(String cpf) {
        logger.info("Consultando tarefas para o CPF: {}", cpf);
        
        // Consulta tarefas ativas atribuídas ao CPF
        List<Task> tarefas = taskService.createTaskQuery()
                .taskAssignee(cpf)
                .active()
                .list();
        
        logger.info("Encontradas {} tarefa(s) para o CPF: {}", tarefas.size(), cpf);
        
        // Converte para DTO
        return tarefas.stream()
                .map(tarefa -> new TarefaDTO(
                        tarefa.getId(),
                        tarefa.getName(),
                        tarefa.getProcessInstanceId()
                ))
                .collect(Collectors.toList());
    }

    /**
     * Completa uma tarefa, passando variáveis ao processo.
     * 
     * @param taskId ID da tarefa a ser completada
     * @param variaveis Mapa de variáveis a serem passadas ao processo
     */
    public void completarTarefa(String taskId, Map<String, Object> variaveis) {
        logger.info("Completando tarefa ID: {} com variáveis: {}", taskId, variaveis);
        
        // Valida se a tarefa existe
        Task task = taskService.createTaskQuery()
                .taskId(taskId)
                .singleResult();
        
        if (task == null) {
            logger.error("Tarefa não encontrada: {}", taskId);
            throw new ResourceNotFoundException("Tarefa", "taskId", taskId);
        }
        
        // Completa a tarefa com as variáveis fornecidas
        taskService.complete(taskId, variaveis);
        
        logger.info("Tarefa completada com sucesso: {}", taskId);
    }
}

