# MultiFlow Backend

Sistema de Aprovação Multi-Instância com Camunda 7 e Spring Boot.

## Como acessar os serviços (definido no .env)

Todos os acessos são configurados via arquivo `backend/.env`.
Edite estes valores para o seu ambiente:

```
# backend/.env
SERVER_PORT=8081                    # Porta do servidor
API_SERVER_URL=http://localhost:8081 # URL base (ex.: http://seven.com:8080)

# Credenciais Camunda (Cockpit/Tasklist)
CAMUNDA_ADMIN_USER=admin
CAMUNDA_ADMIN_PASSWORD=admin
```

Com essas variáveis, os acessos ficam:
- API REST: `${API_SERVER_URL}/multiflow/api/v1`
- Swagger UI: `${API_SERVER_URL}/swagger-ui.html`
- Camunda Cockpit: `${API_SERVER_URL}/camunda`
- H2 Console (se habilitado): `${API_SERVER_URL}/h2-console`

Exemplo produção (seven.com:8080):
```
SERVER_PORT=8080
API_SERVER_URL=http://seven.com:8080
```

## Executar localmente

```
cd backend
cp .env.example .env   # ajuste as variáveis
mvn spring-boot:run
```

Health check:
```
curl ${API_SERVER_URL}/multiflow/api/v1/health
```

## Endpoints principais

- POST `${API_SERVER_URL}/multiflow/api/v1/processo/iniciar`
- GET `${API_SERVER_URL}/multiflow/api/v1/tarefas/cpf/{cpf}`
- POST `${API_SERVER_URL}/multiflow/api/v1/tarefas/{taskId}/completar`

## Documentação adicional

Documentações organizadas em `backend/docs/`:
- `docs/README_ENV.md` (todas as variáveis de ambiente e URLs derivadas do .env)
- `docs/SETUP_SEVEN.md` (configuração para seven.com:8080)
- `docs/QUICK_START_SEVEN.md` (guia rápido em 3 minutos)
- `docs/SWAGGER_GUIDE.md` (como usar o Swagger UI)

## Tecnologias

- Java 17, Spring Boot 3, Camunda 7, H2, Maven, SpringDoc OpenAPI


