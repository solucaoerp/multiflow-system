# 🌐 Configuração para seven.com:8080

Contexto: MultiFlow Backend — tornar a API REST acessível em `seven.com:8080`, com todas as URLs derivadas de `API_SERVER_URL` no `.env`.

## 📋 **Requisito do Cliente**

> "A aplicação deve ser acessada via `seven.com:8080/`"

Isso significa:
- **Domínio:** `seven.com`
- **Porta:** `8080`
- **URLs de Acesso:**
  - API REST: `http://seven.com:8080/multiflow/api/v1`
  - Swagger UI: `http://seven.com:8080/swagger-ui.html`
  - Camunda Cockpit: `http://seven.com:8080/camunda`

---

## 🔧 **Configuração Passo a Passo**

### **1. Criar Arquivo .env**

```bash
cd backend
cp .env.seven.example .env
```

### **2. Editar o Arquivo .env**

Abra o arquivo `backend/.env` e ajuste as seguintes variáveis:

```properties
# ===== SERVIDOR =====
SERVER_PORT=8080
API_SERVER_URL=http://seven.com:8080

# ===== CREDENCIAIS CAMUNDA =====
# URL: http://seven.com:8080/camunda
CAMUNDA_ADMIN_USER=admin_prod
CAMUNDA_ADMIN_PASSWORD=SuaSenhaForteAqui123!

# ===== BANCO DE DADOS =====
DB_URL=jdbc:postgresql://localhost:5432/multiflow_db
DB_USERNAME=multiflow_user
DB_PASSWORD=SenhaBDForteAqui456!
```

### **3. Configurar DNS/Hosts**

#### **Windows:**
Edite: `C:\Windows\System32\drivers\etc\hosts`

```
127.0.0.1  seven.com
```

#### **Linux/Mac:**
Edite: `/etc/hosts`

```
127.0.0.1  seven.com
```

### **4. Executar a Aplicação**

```bash
cd backend
mvn spring-boot:run
```

### **5. Verificar Inicialização**

Você verá o banner:

```
========================================================
     MultiFlow Backend v1.0.0 Iniciado!  
========================================================
  Perfil Ativo: PROD
  Porta: 8080
--------------------------------------------------------
  API REST: http://seven.com:8080/multiflow/api/v1
  Camunda Cockpit: http://seven.com:8080/camunda
--------------------------------------------------------
  Usuário Camunda: admin_prod
========================================================
```

---

## 🧪 **Testar Acesso**

### **1. Health Check:**
```bash
curl http://seven.com:8080/multiflow/api/v1/health
```

**Resposta esperada:** `MultiFlow API está funcionando!`

### **2. Swagger UI:**
Abra o navegador:
```
http://seven.com:8080/swagger-ui.html
```

### **3. Camunda Cockpit:**
Abra o navegador:
```
http://seven.com:8080/camunda
```

**Login:**
- Usuário: (valor de `CAMUNDA_ADMIN_USER` no .env)
- Senha: (valor de `CAMUNDA_ADMIN_PASSWORD` no .env)

---

## 📍 **Todas as URLs em seven.com:8080**

| Serviço | URL Completa |
|---------|--------------|
| **API REST** | `http://seven.com:8080/multiflow/api/v1` |
| **Health Check** | `http://seven.com:8080/multiflow/api/v1/health` |
| **Swagger UI** | `http://seven.com:8080/swagger-ui.html` |
| **OpenAPI JSON** | `http://seven.com:8080/api-docs` |
| **Camunda Cockpit** | `http://seven.com:8080/camunda` |
| **Camunda Tasklist** | `http://seven.com:8080/camunda/app/tasklist` |

---

## 🔐 **Todas as Credenciais (Arquivo .env)**

### **Camunda Cockpit:**
```properties
CAMUNDA_ADMIN_USER=admin_prod
CAMUNDA_ADMIN_PASSWORD=SuaSenhaAqui
```

**Acesso:** `http://seven.com:8080/camunda`

### **Banco de Dados PostgreSQL:**
```properties
DB_USERNAME=multiflow_user
DB_PASSWORD=SenhaBDAqui
```

### **Console H2 (Desabilitado em prod):**
```properties
H2_CONSOLE_ENABLED=false
```

---

## 🌐 **DNS Real (Servidor de Produção)**

Se `seven.com` for um domínio real:

1. Configure o DNS apontando para o IP do servidor
2. No servidor, configure a aplicação normalmente
3. As URLs funcionarão automaticamente

Se usar proxy reverso (Nginx):

```nginx
server {
    listen 80;
    server_name seven.com;

    location / {
        proxy_pass http://localhost:8080;
        proxy_set_header Host $host;
        proxy_set_header X-Real-IP $remote_addr;
        proxy_set_header X-Forwarded-For $proxy_add_x_forwarded_for;
        proxy_set_header X-Forwarded-Proto $scheme;
    }
}
```

---

## 🔄 **Alternar entre Ambientes**

### **Desenvolvimento (localhost:8081):**
```bash
cp .env.example .env
mvn spring-boot:run
```

### **Produção (seven.com:8080):**
```bash
cp .env.seven.example .env
# Editar .env e trocar senhas
mvn spring-boot:run
```

---

## ✅ **Checklist de Configuração**

- [ ] Arquivo `.env` criado a partir de `.env.seven.example`
- [ ] `SERVER_PORT=8080` configurado
- [ ] `API_SERVER_URL=http://seven.com:8080` configurado
- [ ] Senha do Camunda trocada (`CAMUNDA_ADMIN_PASSWORD`)
- [ ] Senha do banco trocada (`DB_PASSWORD`)
- [ ] DNS/Hosts configurado
- [ ] Aplicação iniciada sem erros
- [ ] Health check respondendo
- [ ] Camunda Cockpit acessível

---

## 🆘 **Troubleshooting**

### **Erro: "Porta 8080 já em uso"**
```bash
# Windows
netstat -ano | findstr :8080
taskkill /F /PID <PID>

# Linux
lsof -i :8080
kill -9 <PID>
```

### **Erro: "seven.com não resolve"**
Verifique o arquivo hosts:
- Windows: `C:\Windows\System32\drivers\etc\hosts`
- Linux/Mac: `/etc/hosts`

Deve conter: `127.0.0.1  seven.com`

### **Erro: "Acesso negado ao Camunda"**
Verifique as credenciais no `.env`:
```properties
CAMUNDA_ADMIN_USER=admin_prod
CAMUNDA_ADMIN_PASSWORD=SuaSenhaCorreta
```

---

**Configuração completa para seven.com:8080!** 🚀

