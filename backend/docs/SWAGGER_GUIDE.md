# 📚 Guia do Swagger UI - MultiFlow Backend (API REST)

Contexto: API REST do MultiFlow construída em Spring Boot 3 + Camunda 7, expondo endpoints para iniciar processo, listar tarefas por CPF e completar tarefas (incluindo multi-instância de aprovação).

## 🎯 Acesso

Acesse a documentação interativa da API em:  
**http://localhost:8081/swagger-ui.html**

---

## 🚀 Como Usar o Swagger UI

### 1️⃣ **Explorar os Endpoints**

- Todos os endpoints estão agrupados sob a tag **"MultiFlow API"**
- Clique em qualquer endpoint para ver os detalhes
- Verde (GET), Azul (POST) indicam o método HTTP

### 2️⃣ **Testar um Endpoint**

#### **Exemplo: Iniciar um Processo**

1. Expanda o endpoint **POST /multiflow/api/v1/processo/iniciar**
2. Clique no botão **"Try it out"**
3. Edite o JSON de exemplo:
   ```json
   {
     "iniciadorCpf": "123.456.789-00"
   }
   ```
4. Clique em **"Execute"**
5. Veja a resposta abaixo com o `processInstanceId`

#### **Exemplo: Listar Tarefas**

1. Expanda **GET /multiflow/api/v1/tarefas/cpf/{cpf}**
2. Clique em **"Try it out"**
3. Digite o CPF no campo `cpf`: `123.456.789-00`
4. Clique em **"Execute"**
5. Veja a lista de tarefas retornada

#### **Exemplo: Completar uma Tarefa**

1. Expanda **POST /multiflow/api/v1/tarefas/{taskId}/completar**
2. Clique em **"Try it out"**
3. Cole o `taskId` que você recebeu da listagem
4. Escolha um dos exemplos disponíveis:
   - **"Completar Preparar Envio"** - para criar tarefas de aprovação
   - **"Aprovar Item"** - para aprovar uma tarefa
   - **"Rejeitar Item"** - para rejeitar uma tarefa
5. Clique em **"Execute"**

---

## 📖 **Recursos do Swagger UI**

### **Schemas**

- Clique em **"Schemas"** no final da página
- Veja todos os modelos de dados (DTOs)
- Útil para entender a estrutura dos objetos

### **Exemplos Múltiplos**

O endpoint de completar tarefa tem 3 exemplos diferentes:
1. **Completar Preparar Envio** - Cria tarefas multi-instância
2. **Aprovar Item** - Aprova uma tarefa
3. **Rejeitar Item** - Rejeita uma tarefa

Use o dropdown de exemplos para alternar entre eles.

### **Respostas**

Cada endpoint mostra:
- ✅ Códigos de resposta possíveis (200, 201, 204, 404, 500)
- ✅ Estrutura do JSON de resposta
- ✅ Descrição de cada campo

---

## 🔄 **Fluxo Completo de Teste no Swagger**

### **Passo 1: Iniciar Processo**
```
POST /multiflow/api/v1/processo/iniciar
Body: {"iniciadorCpf": "123.456.789-00"}
```
✅ **Copie o `processInstanceId` retornado**

### **Passo 2: Listar Tarefas do Iniciador**
```
GET /multiflow/api/v1/tarefas/cpf/123.456.789-00
```
✅ **Copie o `taskId` da tarefa "Preparar Envio"**

### **Passo 3: Completar "Preparar Envio"**
```
POST /multiflow/api/v1/tarefas/{taskId}/completar
Body (use o exemplo "Completar Preparar Envio"):
{
  "variaveis": {
    "listaAprovadoresCpf": [
      "111.111.111-11",
      "222.222.222-22",
      "333.333.333-33"
    ]
  }
}
```
✅ **Isso criará 3 tarefas de aprovação paralelas!**

### **Passo 4: Listar Tarefas de um Aprovador**
```
GET /multiflow/api/v1/tarefas/cpf/111.111.111-11
```
✅ **Copie o `taskId` da tarefa "Aprovar Item"**

### **Passo 5: Aprovar**
```
POST /multiflow/api/v1/tarefas/{taskId}/completar
Body (use o exemplo "Aprovar Item"):
{
  "variaveis": {
    "aprovado": true,
    "comentario": "Aprovado com sucesso!"
  }
}
```

### **Passo 6: Repetir para outros aprovadores**
Repita os passos 4 e 5 para `222.222.222-22` e `333.333.333-33`

---

## 🎨 **Dicas do Swagger UI**

### **Filtros**
- Use a caixa de busca no topo para filtrar endpoints
- Digite "tarefas" para ver apenas endpoints de tarefas

### **Try It Out sempre ativo**
- O Swagger está configurado com `tryItOutEnabled=true`
- Todos os endpoints já abrem prontos para teste

### **Syntax Highlight**
- JSON colorido e formatado automaticamente
- Fácil de ler e editar

### **Ordenação**
- Endpoints ordenados por método HTTP (GET, POST)
- Tags ordenadas alfabeticamente

---

## 📊 **Verificar no Camunda Cockpit**

Após executar o fluxo no Swagger, acesse:  
**http://localhost:8081/camunda** (admin/admin)

Lá você pode:
- Ver o diagrama BPMN visual
- Acompanhar as instâncias de processo
- Verificar as variáveis criadas
- Ver o histórico completo

---

## 🗄️ **Verificar no H2 Console**

Para ver os dados no banco:  
**http://localhost:8081/h2-console**

Queries úteis:
```sql
-- Ver todas as tarefas
SELECT * FROM ACT_RU_TASK;

-- Ver variáveis do processo
SELECT * FROM ACT_RU_VARIABLE;
```

---

## 🆘 **Troubleshooting**

### **Erro 404 ao completar tarefa**
- Verifique se o `taskId` está correto
- Use o GET para listar tarefas antes

### **Erro 500**
- Verifique os logs da aplicação
- Certifique-se de que o JSON está correto

### **Não aparece tarefa após iniciar processo**
- Aguarde alguns segundos
- Verifique se o CPF está correto

---

## 📚 **Documentação OpenAPI JSON**

Acesse a especificação OpenAPI completa em:  
**http://localhost:8081/api-docs**

Isso retorna o JSON da especificação OpenAPI 3.0, útil para:
- Importar em ferramentas como Postman
- Gerar clientes automáticos
- Integração com outras ferramentas

---

**Desenvolvido com ❤️ - MultiFlow Team**

