# Contribuindo para o MultiFlow

Primeiramente, obrigado por considerar contribuir para o MultiFlow! 🎉

## 📋 Índice

- [Código de Conduta](#código-de-conduta)
- [Como Posso Contribuir?](#como-posso-contribuir)
- [Processo de Desenvolvimento](#processo-de-desenvolvimento)
- [Guia de Estilo](#guia-de-estilo)
- [Commits](#commits)
- [Pull Requests](#pull-requests)

## 📜 Código de Conduta

Este projeto segue o [Código de Conduta](CODE_OF_CONDUCT.md). Ao participar, você concorda em respeitá-lo.

## 🤝 Como Posso Contribuir?

### Reportando Bugs

- Use o sistema de **Issues** do GitHub
- Verifique se o bug já não foi reportado
- Use um título claro e descritivo
- Descreva os passos para reproduzir o problema
- Inclua screenshots se aplicável
- Mencione a versão do projeto e do Java

### Sugerindo Melhorias

- Use o sistema de **Issues** com a label `enhancement`
- Descreva detalhadamente a melhoria sugerida
- Explique por que essa melhoria seria útil

### Contribuindo com Código

1. **Fork** o repositório
2. **Clone** seu fork localmente
3. Crie uma **branch** para sua feature (`git checkout -b feature/MinhaFeature`)
4. **Commit** suas mudanças
5. **Push** para o seu fork (`git push origin feature/MinhaFeature`)
6. Abra um **Pull Request**

## 🛠️ Processo de Desenvolvimento

### Setup do Ambiente

```bash
# Clone o repositório
git clone https://github.com/seu-usuario/multiflow-system.git
cd multiflow-system/backend

# Configure o .env
cp .env.example .env

# Compile o projeto
mvn clean install

# Execute a aplicação
mvn spring-boot:run
```

### Estrutura de Branches

- `main`: código de produção
- `develop`: desenvolvimento ativo
- `feature/*`: novas funcionalidades
- `bugfix/*`: correções de bugs
- `hotfix/*`: correções urgentes de produção

### Executando Testes

```bash
# Executar todos os testes
mvn test

# Executar com coverage
mvn test jacoco:report
```

## 🎨 Guia de Estilo

### Java

- Siga as convenções do [Google Java Style Guide](https://google.github.io/styleguide/javaguide.html)
- Use **4 espaços** para indentação
- Máximo de **120 caracteres** por linha
- Nomes de classes: **PascalCase**
- Nomes de métodos e variáveis: **camelCase**
- Constantes: **SNAKE_CASE_UPPERCASE**

### Documentação

- Todas as classes públicas devem ter JavaDoc
- Métodos públicos devem ter documentação descrevendo:
  - O que o método faz
  - Parâmetros (`@param`)
  - Retorno (`@return`)
  - Exceções (`@throws`)

Exemplo:

```java
/**
 * Inicia uma nova instância do processo MultiFlow Approval.
 * 
 * @param iniciadorCpf CPF do usuário que iniciará o processo
 * @return ID da instância do processo criada
 * @throws IllegalArgumentException se o CPF for inválido
 */
public String iniciarProcesso(String iniciadorCpf) {
    // implementação
}
```

## 💬 Commits

### Formato de Commit

Use a convenção **Conventional Commits**:

```
<tipo>(<escopo>): <descrição>

[corpo opcional]

[rodapé opcional]
```

#### Tipos:

- `feat`: nova funcionalidade
- `fix`: correção de bug
- `docs`: alterações em documentação
- `style`: formatação, sem mudança de código
- `refactor`: refatoração de código
- `test`: adição ou correção de testes
- `chore`: tarefas de build, configurações

#### Exemplos:

```bash
feat(api): adiciona endpoint para listar processos
fix(service): corrige erro ao completar tarefa multi-instância
docs(readme): atualiza instruções de instalação
refactor(controller): melhora tratamento de exceções
test(service): adiciona testes para MultiFlowService
```

## 🔀 Pull Requests

### Checklist

Antes de abrir um PR, verifique:

- [ ] O código compila sem erros
- [ ] Todos os testes passam
- [ ] Documentação foi atualizada
- [ ] Commits seguem o padrão do projeto
- [ ] Branch está atualizada com `main`/`develop`
- [ ] Não há conflitos de merge

### Template de PR

```markdown
## Descrição
Breve descrição do que foi alterado/adicionado.

## Tipo de Mudança
- [ ] Bug fix
- [ ] Nova funcionalidade
- [ ] Breaking change
- [ ] Documentação

## Como Testar
1. Passo 1
2. Passo 2
3. ...

## Screenshots (se aplicável)
```

### Revisão de Código

- PRs serão revisados por pelo menos um maintainer
- Mudanças solicitadas devem ser implementadas
- Após aprovação, o PR será merged

## 📞 Dúvidas?

Abra uma **Issue** com a label `question` ou entre em contato:
- Email: contato@multiflow.com

## 🙏 Agradecimentos

Agradecemos a todos os contribuidores que ajudam a tornar o MultiFlow melhor!

---

**Obrigado por contribuir! 🚀**

