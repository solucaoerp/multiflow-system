# 🔧 Guia de Configuração - MultiFlow Backend

Contexto: este backend fornece uma API REST para um fluxo de aprovação multi-instância (Camunda 7). Aqui você encontra como configurar portas, URLs, credenciais (Camunda/DB) e como esses valores impactam os acessos (API, Swagger, Camunda, H2).

## 📋 Todas as Credenciais e Configurações

### 🌐 **Acesso aos Serviços**

#### **Ambiente de Desenvolvimento (Local)**

| Serviço | URL | Usuário | Senha |
|---------|-----|---------|-------|
| **API REST** | http://localhost:8081/multiflow/api/v1 | - | - |
| **Swagger UI** | http://localhost:8081/swagger-ui.html | - | - |
| **Camunda Cockpit** | http://localhost:8081/camunda | `admin` | `admin` |
| **H2 Console** | http://localhost:8081/h2-console | `sa` | *(vazio)* |

#### **Ambiente de Produção (seven.com:8080)**

| Serviço | URL | Usuário | Senha |
|---------|-----|---------|-------|
| **API REST** | http://seven.com:8080/multiflow/api/v1 | - | - |
| **Swagger UI** | http://seven.com:8080/swagger-ui.html | - | - |
| **Camunda Cockpit** | http://seven.com:8080/camunda | `admin_prod` | *configurar no .env* |
| **H2 Console** | ❌ DESABILITADO | - | - |

---

## 🔐 **Configuração de Usuários e Senhas**

### **1. Arquivo .env para Desenvolvimento**

Crie `backend/.env`:

```properties
# Servidor
SERVER_PORT=8081
SPRING_PROFILES_ACTIVE=dev

# Camunda (Desenvolvimento)
CAMUNDA_ADMIN_USER=admin
CAMUNDA_ADMIN_PASSWORD=admin
CAMUNDA_ADMIN_FIRSTNAME=Admin
CAMUNDA_ADMIN_LASTNAME=User

# Banco H2 (Desenvolvimento)
DB_USERNAME=sa
DB_PASSWORD=
H2_CONSOLE_ENABLED=true
```

### **2. Arquivo .env para Produção (seven.com:8080)**

Crie `backend/.env`:

```properties
# Servidor
SERVER_PORT=8080
SPRING_PROFILES_ACTIVE=prod
SERVER_CONTEXT_PATH=

# URL da API
API_SERVER_URL=http://seven.com:8080
API_SERVER_DESCRIPTION=Servidor de Produção

# Camunda (Produção - TROCAR SENHAS!)
CAMUNDA_ADMIN_USER=admin_prod
CAMUNDA_ADMIN_PASSWORD=SenhaSuperSegura2025!
CAMUNDA_ADMIN_FIRSTNAME=Admin
CAMUNDA_ADMIN_LASTNAME=Producao

# Banco PostgreSQL (Produção)
DB_URL=jdbc:postgresql://localhost:5432/multiflow_db
DB_DRIVER=org.postgresql.Driver
DB_USERNAME=multiflow_admin
DB_PASSWORD=SenhaBD_Forte_2025!
DB_PLATFORM=org.hibernate.dialect.PostgreSQLDialect

# Segurança
H2_CONSOLE_ENABLED=false
SWAGGER_ENABLED=false

# Logging
LOG_LEVEL_ROOT=WARN
LOG_LEVEL_CAMUNDA=INFO
LOG_LEVEL_MULTIFLOW=INFO

# CORS
CORS_ALLOWED_ORIGINS=http://seven.com,https://seven.com
```

---

## 🎯 **Como Configurar para seven.com:8080**

### **Opção 1: Via Arquivo .env (Recomendado)**

```bash
cd backend

# Criar arquivo .env
cat > .env << 'EOF'
SERVER_PORT=8080
API_SERVER_URL=http://seven.com:8080
CAMUNDA_ADMIN_USER=admin_prod
CAMUNDA_ADMIN_PASSWORD=MinhaS3nhaF0rt3!
SPRING_PROFILES_ACTIVE=prod
EOF

# Executar
mvn spring-boot:run
```

### **Opção 2: Via Parâmetros na Linha de Comando**

```bash
java -jar multiflow-backend.jar \
  --server.port=8080 \
  --api.server.url=http://seven.com:8080 \
  --camunda.bpm.admin-user.id=admin_prod \
  --camunda.bpm.admin-user.password=MinhaS3nhaF0rt3!
```

### **Opção 3: Via Variáveis de Ambiente do Sistema**

```bash
export SERVER_PORT=8080
export API_SERVER_URL=http://seven.com:8080
export CAMUNDA_ADMIN_USER=admin_prod
export CAMUNDA_ADMIN_PASSWORD=MinhaS3nhaF0rt3!
export SPRING_PROFILES_ACTIVE=prod

java -jar multiflow-backend.jar
```

---

## 🗄️ **Configuração de Banco de Dados**

### **Desenvolvimento (H2 em Memória)**

```properties
DB_URL=jdbc:h2:mem:multiflowdb
DB_DRIVER=org.h2.Driver
DB_USERNAME=sa
DB_PASSWORD=
DB_PLATFORM=org.hibernate.dialect.H2Dialect
H2_CONSOLE_ENABLED=true
```

### **Produção (PostgreSQL)**

```properties
DB_URL=jdbc:postgresql://seu-servidor:5432/multiflow
DB_DRIVER=org.postgresql.Driver
DB_USERNAME=multiflow_user
DB_PASSWORD=senha_db_segura
DB_PLATFORM=org.hibernate.dialect.PostgreSQLDialect
H2_CONSOLE_ENABLED=false
```

### **Produção (MySQL)**

```properties
DB_URL=jdbc:mysql://seu-servidor:3306/multiflow?useSSL=true
DB_DRIVER=com.mysql.cj.jdbc.Driver
DB_USERNAME=multiflow_user
DB_PASSWORD=senha_db_segura
DB_PLATFORM=org.hibernate.dialect.MySQL8Dialect
H2_CONSOLE_ENABLED=false
```

---

## 🔄 **Todas as Variáveis de Ambiente Disponíveis**

### **Servidor**
- `SERVER_PORT`: Porta do servidor (padrão: 8081)
- `SERVER_CONTEXT_PATH`: Caminho de contexto (padrão: vazio)
- `API_SERVER_URL`: URL da API (padrão: http://localhost:8081)
- `API_SERVER_DESCRIPTION`: Descrição do servidor (padrão: Servidor de Desenvolvimento)
- `SPRING_PROFILES_ACTIVE`: Perfil ativo (dev/prod)

### **Banco de Dados**
- `DB_URL`: URL de conexão JDBC
- `DB_DRIVER`: Driver JDBC
- `DB_USERNAME`: Usuário do banco
- `DB_PASSWORD`: Senha do banco
- `DB_PLATFORM`: Dialeto do Hibernate
- `DB_POOL_MAX_SIZE`: Tamanho máximo do pool (padrão: 10)
- `DB_POOL_MIN_IDLE`: Conexões ociosas mínimas (padrão: 5)
- `DB_POOL_TIMEOUT`: Timeout de conexão (padrão: 30000)

### **Camunda**
- `CAMUNDA_ADMIN_USER`: Usuário admin
- `CAMUNDA_ADMIN_PASSWORD`: Senha admin
- `CAMUNDA_ADMIN_FIRSTNAME`: Nome do admin
- `CAMUNDA_ADMIN_LASTNAME`: Sobrenome do admin
- `CAMUNDA_JOB_EXECUTOR_ENABLED`: Habilitar executor de jobs (true/false)
- `CAMUNDA_METRICS_ENABLED`: Habilitar métricas (true/false)
- `CAMUNDA_AUTO_DEPLOYMENT_ENABLED`: Auto-deploy de BPMN (true/false)
- `CAMUNDA_HISTORY_LEVEL`: Nível de histórico (full/audit/activity/none)
- `CAMUNDA_ENFORCE_TTL`: Forçar TTL do histórico (true/false)

### **Swagger/OpenAPI**
- `SWAGGER_ENABLED`: Habilitar Swagger UI (true/false)
- `SWAGGER_PATH`: Caminho do Swagger (padrão: /swagger-ui.html)
- `API_DOCS_PATH`: Caminho da especificação OpenAPI (padrão: /api-docs)

### **H2 Console**
- `H2_CONSOLE_ENABLED`: Habilitar console H2 (true/false)
- `H2_CONSOLE_PATH`: Caminho do console (padrão: /h2-console)

### **Logging**
- `LOG_LEVEL_ROOT`: Nível root (INFO/DEBUG/WARN/ERROR)
- `LOG_LEVEL_CAMUNDA`: Nível Camunda
- `LOG_LEVEL_MULTIFLOW`: Nível MultiFlow
- `LOG_LEVEL_SPRING_WEB`: Nível Spring Web

### **CORS**
- `CORS_ALLOWED_ORIGINS`: Origens permitidas
- `CORS_ALLOWED_METHODS`: Métodos permitidos
- `CORS_ALLOWED_HEADERS`: Headers permitidos
- `CORS_ALLOW_CREDENTIALS`: Permitir credenciais (true/false)

### **JPA/Hibernate**
- `JPA_SHOW_SQL`: Mostrar SQL (true/false)
- `JPA_DDL_AUTO`: Estratégia DDL (update/validate/create/create-drop)

---

## ✅ **Checklist de Segurança para Produção**

- [ ] Trocar `CAMUNDA_ADMIN_PASSWORD` para senha forte
- [ ] Trocar `DB_PASSWORD` para senha forte
- [ ] Configurar `H2_CONSOLE_ENABLED=false`
- [ ] Configurar `SWAGGER_ENABLED=false` (ou restringir acesso)
- [ ] Configurar `JPA_SHOW_SQL=false`
- [ ] Configurar `LOG_LEVEL_ROOT=WARN` ou `ERROR`
- [ ] Configurar banco de dados real (PostgreSQL/MySQL)
- [ ] Configurar `CORS_ALLOWED_ORIGINS` para domínios específicos
- [ ] Configurar `JPA_DDL_AUTO=validate` (não use `update` em prod!)
- [ ] Habilitar HTTPS via proxy reverso (Nginx/Apache)

---

## 🧪 **Testar Configurações**

```bash
# 1. Verificar variáveis carregadas
env | grep -E "(SERVER|DB|CAMUNDA)"

# 2. Testar conectividade
curl http://seven.com:8080/multiflow/api/v1/health

# 3. Testar autenticação Camunda
curl -u admin_prod:SuaSenha http://seven.com:8080/camunda/api/engine/engine

# 4. Verificar logs
tail -f logs/spring.log
```

---

**Configuração 100% desacoplada e profissional!** 🚀

