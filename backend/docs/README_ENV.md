# 📋 Guia Completo de Variáveis de Ambiente

Contexto: documento do MultiFlow Backend — API REST em Spring Boot + Camunda 7 para fluxo de aprovação multi-instância.

## 🎯 **Todas as Portas, Usuários e Senhas estão no arquivo .env**

Este projeto está **100% configurável** via arquivo `.env`. Nenhuma configuração está hardcoded!

---

## 📁 **Arquivos de Configuração Disponíveis**

| Arquivo | Propósito |
|---------|-----------|
| `.env.example` | Template para desenvolvimento local (porta 8081) |
| `.env.seven.example` | Template para **seven.com:8080** (PRODUÇÃO) |
| `backend/SETUP_SEVEN.md` | Guia completo para configurar seven.com:8080 |

---

## 🌐 **Configuração para seven.com:8080**

### **Passo 1: Criar o arquivo .env**

```bash
cd backend
cp .env.seven.example .env
```

### **Passo 2: Editar o arquivo .env**

Abra `backend/.env` e configure:

```properties
# ===== SERVIDOR - seven.com:8080 =====
SERVER_PORT=8080
API_SERVER_URL=http://seven.com:8080
API_SERVER_DESCRIPTION=Servidor de Produção
SERVER_CONTEXT_PATH=

# ===== PERFIL =====
SPRING_PROFILES_ACTIVE=prod

# ===== CAMUNDA - Usuário e Senha =====
# URL: http://seven.com:8080/camunda
CAMUNDA_ADMIN_USER=admin_prod
CAMUNDA_ADMIN_PASSWORD=SuaSenhaForteAqui123!
CAMUNDA_ADMIN_FIRSTNAME=Admin
CAMUNDA_ADMIN_LASTNAME=Producao

# ===== BANCO DE DADOS - Usuário e Senha =====
DB_URL=jdbc:postgresql://localhost:5432/multiflow_db
DB_DRIVER=org.postgresql.Driver
DB_USERNAME=multiflow_user
DB_PASSWORD=SenhaBDForteAqui456!
DB_PLATFORM=org.hibernate.dialect.PostgreSQLDialect

# ===== H2 CONSOLE - Desabilitado em produção =====
H2_CONSOLE_ENABLED=false

# ===== SWAGGER - Opcional em produção =====
SWAGGER_ENABLED=false
```

### **Passo 3: Configurar DNS**

Adicione ao arquivo hosts:

**Windows:** `C:\Windows\System32\drivers\etc\hosts`
**Linux/Mac:** `/etc/hosts`

```
127.0.0.1  seven.com
```

### **Passo 4: Executar**

```bash
mvn spring-boot:run
```

### **Passo 5: Acessar**

```
http://seven.com:8080/multiflow/api/v1
http://seven.com:8080/swagger-ui.html
http://seven.com:8080/camunda
```

---

## 🔐 **Todas as Credenciais Configuráveis**

### **1. Camunda Cockpit**

**URL:** `http://seven.com:8080/camunda`

**Variáveis no .env:**
```properties
CAMUNDA_ADMIN_USER=admin_prod
CAMUNDA_ADMIN_PASSWORD=SuaSenhaAqui
```

### **2. Banco de Dados PostgreSQL**

**Variáveis no .env:**
```properties
DB_URL=jdbc:postgresql://localhost:5432/multiflow_db
DB_USERNAME=multiflow_user
DB_PASSWORD=SenhaBDAqui
```

### **3. Console H2 (Apenas Dev)**

**URL:** `http://localhost:8081/h2-console`

**Variáveis no .env:**
```properties
H2_CONSOLE_ENABLED=true
DB_USERNAME=sa
DB_PASSWORD=
```

---

## 📊 **Todas as Variáveis de Ambiente Disponíveis**

### **🌐 Servidor**
```properties
SERVER_PORT=8080                               # Porta do servidor
API_SERVER_URL=http://seven.com:8080           # URL base da API
API_SERVER_DESCRIPTION=Servidor de Produção    # Descrição do servidor
SERVER_CONTEXT_PATH=                           # Contexto (vazio = raiz)
SPRING_PROFILES_ACTIVE=prod                    # Perfil (dev/prod)
```

### **🗄️ Banco de Dados**
```properties
DB_URL=jdbc:postgresql://localhost:5432/multiflow_db
DB_DRIVER=org.postgresql.Driver
DB_USERNAME=multiflow_user                     # ← USUÁRIO DO BANCO
DB_PASSWORD=SenhaBDForte                       # ← SENHA DO BANCO
DB_PLATFORM=org.hibernate.dialect.PostgreSQLDialect
DB_POOL_MAX_SIZE=50
DB_POOL_MIN_IDLE=10
DB_POOL_TIMEOUT=30000
```

### **🔧 Camunda BPM**
```properties
CAMUNDA_ADMIN_USER=admin_prod                  # ← USUÁRIO CAMUNDA
CAMUNDA_ADMIN_PASSWORD=SenhaCamundaForte      # ← SENHA CAMUNDA
CAMUNDA_ADMIN_FIRSTNAME=Admin
CAMUNDA_ADMIN_LASTNAME=Producao
CAMUNDA_JOB_EXECUTOR_ENABLED=true
CAMUNDA_METRICS_ENABLED=true
CAMUNDA_AUTO_DEPLOYMENT_ENABLED=true
CAMUNDA_HISTORY_LEVEL=full
CAMUNDA_ENFORCE_TTL=true
```

### **🔍 Console H2**
```properties
H2_CONSOLE_ENABLED=false                       # true/false
H2_CONSOLE_PATH=/h2-console
```

### **📚 Swagger / OpenAPI**
```properties
SWAGGER_ENABLED=true                           # true/false
SWAGGER_PATH=/swagger-ui.html
API_DOCS_PATH=/api-docs
```

### **📝 Logging**
```properties
LOG_LEVEL_ROOT=WARN
LOG_LEVEL_CAMUNDA=INFO
LOG_LEVEL_MULTIFLOW=INFO
LOG_LEVEL_SPRING_WEB=WARN
```

### **🌍 CORS**
```properties
CORS_ALLOWED_ORIGINS=http://seven.com:8080,https://seven.com
CORS_ALLOWED_METHODS=GET,POST,PUT,DELETE,OPTIONS,PATCH
CORS_ALLOWED_HEADERS=*
CORS_ALLOW_CREDENTIALS=true
```

### **💾 JPA/Hibernate**
```properties
JPA_SHOW_SQL=false
JPA_DDL_AUTO=validate                          # update/validate/create/create-drop
```

---

## 📍 **URLs de Acesso com seven.com:8080**

Quando configurado com `SERVER_PORT=8080` e `API_SERVER_URL=http://seven.com:8080`:

| Serviço | URL | Credenciais |
|---------|-----|-------------|
| **API REST** | http://seven.com:8080/multiflow/api/v1 | - |
| **Health Check** | http://seven.com:8080/multiflow/api/v1/health | - |
| **Swagger UI** | http://seven.com:8080/swagger-ui.html | - |
| **OpenAPI Spec** | http://seven.com:8080/api-docs | - |
| **Camunda Cockpit** | http://seven.com:8080/camunda | `CAMUNDA_ADMIN_USER` / `CAMUNDA_ADMIN_PASSWORD` |
| **Camunda Tasklist** | http://seven.com:8080/camunda/app/tasklist | `CAMUNDA_ADMIN_USER` / `CAMUNDA_ADMIN_PASSWORD` |
| **H2 Console** | ❌ Desabilitado em prod | - |

---

## ✅ **Checklist de Segurança**

Antes de ir para produção:

- [ ] Arquivo `.env` criado (não está no Git)
- [ ] `SERVER_PORT=8080` configurado
- [ ] `API_SERVER_URL=http://seven.com:8080` configurado
- [ ] `CAMUNDA_ADMIN_PASSWORD` trocado (senha forte!)
- [ ] `DB_PASSWORD` trocado (senha forte!)
- [ ] `H2_CONSOLE_ENABLED=false` em produção
- [ ] `SWAGGER_ENABLED=false` ou restrito em produção
- [ ] `JPA_SHOW_SQL=false` em produção
- [ ] `JPA_DDL_AUTO=validate` em produção (não update!)
- [ ] `LOG_LEVEL_ROOT=WARN` ou `ERROR` em produção
- [ ] `CORS_ALLOWED_ORIGINS` configurado corretamente
- [ ] Banco de dados real (PostgreSQL/MySQL)

---

## 🧪 **Testar Configuração**

```bash
# 1. Verificar se variáveis foram carregadas
cd backend
mvn spring-boot:run

# 2. Testar health check
curl http://seven.com:8080/multiflow/api/v1/health

# 3. Abrir Swagger
# Navegador: http://seven.com:8080/swagger-ui.html

# 4. Abrir Camunda Cockpit
# Navegador: http://seven.com:8080/camunda
# Login com CAMUNDA_ADMIN_USER e CAMUNDA_ADMIN_PASSWORD
```

---

## 🔄 **Alternar entre Ambientes**

### **Desenvolvimento Local (8081):**
```bash
cp .env.example .env
mvn spring-boot:run
# Acesse: http://localhost:8081
```

### **Produção seven.com (8080):**
```bash
cp .env.seven.example .env
# Editar .env e trocar senhas
mvn spring-boot:run
# Acesse: http://seven.com:8080
```

---

## 🆘 **Troubleshooting**

### **Variáveis não estão sendo carregadas?**

Verifique se o arquivo `.env` está em `backend/.env`:
```bash
ls -la backend/.env
```

Se não existir, crie:
```bash
cd backend
cp .env.example .env
```

### **Porta 8080 já em uso?**

```bash
# Windows
netstat -ano | findstr :8080
taskkill /F /PID <PID>

# Linux
lsof -i :8080
kill -9 <PID>

# Ou mude a porta no .env
SERVER_PORT=8081
```

### **seven.com não resolve?**

Adicione ao arquivo hosts:
- Windows: `C:\Windows\System32\drivers\etc\hosts`
- Linux/Mac: `/etc/hosts`

```
127.0.0.1  seven.com
```

---

**Todas as configurações em um único lugar (.env)!** 🚀

**Nenhuma senha ou porta está hardcoded no código!** ✅

