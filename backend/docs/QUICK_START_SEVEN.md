# ⚡ Quick Start - seven.com:8080

Contexto: MultiFlow Backend — execução rápida da API REST (Spring Boot + Camunda 7) acessível em `seven.com:8080`.

## 🎯 Requisito do Cliente

> "Aplicação acessada via `seven.com:8080/`"

## ⏱️ **Configuração Rápida (3 minutos)**

### **1. Criar arquivo .env**

```bash
cd backend
cat > .env << 'EOF'
SERVER_PORT=8080
API_SERVER_URL=http://seven.com:8080
SPRING_PROFILES_ACTIVE=prod
CAMUNDA_ADMIN_USER=admin_prod
CAMUNDA_ADMIN_PASSWORD=Admin2025!
DB_URL=jdbc:h2:mem:multiflowdb
DB_DRIVER=org.h2.Driver
DB_USERNAME=sa
DB_PASSWORD=
H2_CONSOLE_ENABLED=false
SWAGGER_ENABLED=true
CORS_ALLOWED_ORIGINS=http://seven.com:8080
EOF
```

### **2. Configurar hosts**

**Windows:**
```powershell
# Executar como Administrador
Add-Content C:\Windows\System32\drivers\etc\hosts "127.0.0.1  seven.com"
```

**Linux/Mac:**
```bash
sudo sh -c 'echo "127.0.0.1  seven.com" >> /etc/hosts'
```

### **3. Executar**

```bash
mvn spring-boot:run
```

### **4. Acessar**

Abra o navegador:

```
✅ API: http://seven.com:8080/multiflow/api/v1/health
✅ Swagger: http://seven.com:8080/swagger-ui.html
✅ Camunda: http://seven.com:8080/camunda
   Login: admin_prod / Admin2025!
```

---

## 📍 **Todas as URLs**

| Serviço | URL |
|---------|-----|
| API REST | `http://seven.com:8080/multiflow/api/v1` |
| Swagger UI | `http://seven.com:8080/swagger-ui.html` |
| Camunda Cockpit | `http://seven.com:8080/camunda` |
| OpenAPI JSON | `http://seven.com:8080/api-docs` |

---

## 🔐 **Credenciais**

Todas configuradas no arquivo `.env`:

| Serviço | Variável | Valor Padrão |
|---------|----------|--------------|
| Camunda | `CAMUNDA_ADMIN_USER` | `admin_prod` |
| Camunda | `CAMUNDA_ADMIN_PASSWORD` | `Admin2025!` |
| Banco | `DB_USERNAME` | `sa` |
| Banco | `DB_PASSWORD` | *(vazio)* |

---

## ✅ **Verificar Funcionamento**

```bash
# Health Check
curl http://seven.com:8080/multiflow/api/v1/health

# Iniciar Processo
curl -X POST http://seven.com:8080/multiflow/api/v1/processo/iniciar \
  -H "Content-Type: application/json" \
  -d '{"iniciadorCpf": "123.456.789-00"}'

# Listar Tarefas
curl http://seven.com:8080/multiflow/api/v1/tarefas/cpf/123.456.789-00
```

---

## 🔄 **Trocar para Localhost**

Basta mudar no `.env`:

```properties
SERVER_PORT=8081
API_SERVER_URL=http://localhost:8081
```

---

**Pronto! Aplicação rodando em seven.com:8080!** 🚀

