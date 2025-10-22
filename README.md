# MultiFlow System

Backend (API REST) em Spring Boot + Camunda 7 para um fluxo de aprovação multi-instância.

## O que este servidor faz (requisitos atendidos)

- Cria uma API que inicia um processo no Camunda atribuindo a primeira tarefa ao CPF do iniciador.
- Ao completar a tarefa inicial, gera tarefas de aprovação em paralelo (multi-instância) para dois (ou mais) CPFs; cada aprovador conclui a sua própria tarefa.
- Pode ser acessado em seven.com:8080 quando configurado via .env.

## Como acessar (sempre via .env)

O servidor lê `backend/.env`. Defina ao menos:
- SERVER_PORT (ex.: 8081 ou 8080)
- API_SERVER_URL (ex.: http://localhost:8081 ou http://seven.com:8080)

URLs derivadas de `${API_SERVER_URL}`:
- API: `${API_SERVER_URL}/multiflow/api/v1`
- Swagger: `${API_SERVER_URL}/swagger-ui.html`
- Camunda: `${API_SERVER_URL}/camunda`
- H2: `${API_SERVER_URL}/h2-console` (se habilitado)

Templates:
- Desenvolvimento: `backend/.env.example` → copie para `backend/.env`
- seven.com: `backend/.env.seven.example` → copie para `backend/.env`

## Como executar

Pré-requisitos: Java 17+, Maven 3.6+

```
cd backend
mvn clean install
mvn spring-boot:run
```

Se for usar `seven.com` localmente, adicione ao hosts: `127.0.0.1 seven.com`.

## Endpoints principais (prefixo /multiflow/api/v1)

- POST `/processo/iniciar` → inicia processo com `{ "iniciadorCpf": "..." }`
- GET `/tarefas/cpf/{cpf}` → lista tarefas do CPF
- POST `/tarefas/{taskId}/completar` → completa tarefa; para multi-instância envie `{ "variaveis": { "listaAprovadoresCpf": ["111...", "222..."] } }`

## Processo (BPMN)

- Arquivo: `backend/src/main/resources/multiflow_approval.bpmn`
- Tarefa “Preparar Envio”: assignee = `${iniciadorCpf}`
- Tarefa “Aprovar Item” (multi-instância paralela): collection = `listaAprovadoresCpf`, element = `aprovadorCpf`, assignee = `${aprovadorCpf}`

## Documentação adicional

Consulte `backend/docs/` para guias de ambiente, seven.com e Swagger.


