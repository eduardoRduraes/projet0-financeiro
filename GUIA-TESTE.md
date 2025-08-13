# Guia Completo para Testar a Aplicação

Este guia mostra como testar completamente o sistema financeiro, desde a configuração do banco até o uso da interface web.

## 1. Pré-requisitos

- Java 8+ instalado
- Maven 3.6+ instalado
- Docker e Docker Compose instalados
- Servidor de aplicação (Tomcat, WildFly, etc.)

## 2. Configuração do Banco de Dados

### Iniciar o PostgreSQL com Docker

```bash
# Iniciar o banco de dados
docker-compose up -d

# Verificar se está rodando
docker-compose ps

# Ver logs (opcional)
docker-compose logs postgres
```

### Verificar se as tabelas foram criadas

```bash
# Listar tabelas
docker-compose exec postgres psql -U root -d projeto_financeiro -c "\dt"

# Verificar dados
docker-compose exec postgres psql -U root -d projeto_financeiro -c "SELECT COUNT(*) FROM pessoa;"
```

## 3. Compilação e Build

### Compilar o projeto

```bash
# Limpar e compilar
mvn clean compile

# Gerar o WAR
mvn clean package
```

O arquivo `projeto-financeiro.war` será gerado em `target/`.

## 4. Deploy da Aplicação

### Opção A: Tomcat 9+

**IMPORTANTE**: Para Tomcat 9+, certifique-se de que as dependências CDI estão configuradas no `pom.xml`:

```xml
<!-- CDI API -->
<dependency>
    <groupId>javax.enterprise</groupId>
    <artifactId>cdi-api</artifactId>
    <version>2.0</version>
</dependency>
<!-- Implementação CDI para Tomcat -->
<dependency>
    <groupId>org.jboss.weld.servlet</groupId>
    <artifactId>weld-servlet-core</artifactId>
    <version>3.1.9.Final</version>
</dependency>
```

E que o arquivo `WEB-INF/beans.xml` esteja configurado para CDI 2.0.

1. Copie o WAR para o diretório webapps do Tomcat:
   ```bash
   copy target\projeto-financeiro.war C:\apache-tomcat\webapps\
   ```

2. Inicie o Tomcat:
   ```bash
   # Windows
   C:\apache-tomcat\bin\startup.bat
   
   # Linux/Mac
   ./apache-tomcat/bin/startup.sh
   ```

3. Acesse: `http://localhost:8080/projeto-financeiro`

### Opção B: Maven Plugin (Desenvolvimento)

```bash
# Usar plugin Maven para Tomcat (se configurado)
mvn tomcat7:run
```

### Opção C: IDE

1. Configure o servidor na sua IDE (IntelliJ, Eclipse)
2. Adicione o projeto como artefato
3. Execute em modo debug

## 5. Acessar a Aplicação

### URL Principal

```
http://localhost:8080/projeto-financeiro
```

### Navegação

1. **Página Inicial**: `http://localhost:8080/projeto-financeiro/index.xhtml`
2. **Sistema Financeiro**: Clique em "Sistema Financeiro" ou acesse:
   ```
   http://localhost:8080/projeto-financeiro/financeiro/pessoas.xhtml
   ```

## 6. Testando as Funcionalidades

### 6.1 Visualizar Dados Existentes

1. Acesse a tela principal do sistema financeiro
2. Você deve ver uma tabela com pessoas e salários
3. Use os filtros para buscar dados específicos

### 6.2 Gerenciar Cargos

1. Clique em "Gerenciar Cargos" no menu lateral
2. **Criar novo cargo**:
   - Clique em "Novo Cargo"
   - Digite o nome (ex: "Analista Senior")
   - Clique em "Salvar"
3. **Editar cargo**:
   - Clique no ícone de edição na tabela
   - Modifique o nome
   - Clique em "Salvar"
4. **Excluir cargo**:
   - Clique no ícone de exclusão
   - Confirme a exclusão

### 6.3 Gerenciar Vencimentos

1. Clique em "Gerenciar Vencimentos"
2. **Criar novo vencimento**:
   - Clique em "Novo Vencimento"
   - Preencha:
     - Descrição: "Adicional Periculosidade"
     - Tipo: CREDITO ou DEBITO
     - Valor: 500.00
   - Clique em "Salvar"
3. **Editar/Excluir**: Similar aos cargos

### 6.4 Gerenciar Pessoas

1. **Criar nova pessoa**:
   - Clique em "Nova Pessoa"
   - Preencha:
     - Nome: "João da Silva"
     - Cargo: Selecione da lista
   - Clique em "Salvar"
2. **Editar pessoa**:
   - Clique no ícone de edição
   - Modifique os dados
   - Clique em "Salvar"

### 6.5 Calcular Salários

1. **Cálculo Síncrono**:
   - Clique em "Calcular Salários"
   - Aguarde o processamento
   - Veja os resultados na tabela

2. **Cálculo Assíncrono**:
   - Clique em "Calcular (Assíncrono)"
   - O processamento ocorre em background
   - Atualize a página para ver os resultados

### 6.6 Filtros e Navegação

1. **Filtrar por nome**: Digite no campo de filtro da coluna "Nome"
2. **Filtrar por cargo**: Use o filtro da coluna "Cargo"
3. **Ordenação**: Clique nos cabeçalhos das colunas
4. **Paginação**: Use os controles na parte inferior

## 7. Testes de Validação

### 7.1 Validações de Campo

1. Tente criar um cargo sem nome → Deve mostrar erro
2. Tente criar vencimento com valor negativo → Deve mostrar erro
3. Tente criar pessoa sem nome → Deve mostrar erro

### 7.2 Regras de Negócio

1. **Cálculo de Salário**:
   - Crie uma pessoa com cargo
   - Associe vencimentos CREDITO e DEBITO ao cargo
   - Execute o cálculo
   - Verifique se o salário = CREDITOS - DEBITOS

2. **Relacionamentos**:
   - Tente excluir um cargo que tem pessoas → Deve mostrar erro
   - Tente excluir vencimento associado a cargo → Deve mostrar erro

## 8. Testes de Performance

### 8.1 Carga de Dados

```sql
-- Conectar ao banco e inserir mais dados para teste
docker-compose exec postgres psql -U root -d projeto_financeiro

-- Inserir mais pessoas (exemplo)
INSERT INTO pessoa (nome_pessoa, cargo_id) 
SELECT 'Pessoa Teste ' || generate_series(1,100), 1;
```

### 8.2 Teste de Cálculo em Massa

1. Com muitas pessoas cadastradas
2. Execute o cálculo de salários
3. Verifique o tempo de processamento
4. Compare cálculo síncrono vs assíncrono

## 9. Verificação de Logs

### 9.1 Logs da Aplicação

- Verifique os logs do servidor de aplicação
- Procure por erros ou warnings
- Monitore consultas SQL (se habilitado)

### 9.2 Logs do Banco

```bash
# Ver logs do PostgreSQL
docker-compose logs postgres

# Logs em tempo real
docker-compose logs -f postgres
```

## 10. Cenários de Teste Completos

### Cenário 1: Fluxo Completo

1. Criar novo cargo "Estagiário"
2. Criar vencimentos para estagiário:
   - Salário Base: R$ 1.200,00 (CREDITO)
   - Vale Transporte: R$ 150,00 (CREDITO)
   - INSS: R$ 120,00 (DEBITO)
3. Associar vencimentos ao cargo
4. Criar pessoa "Maria Estagiária" com cargo "Estagiário"
5. Calcular salários
6. Verificar se o salário = 1.200 + 150 - 120 = R$ 1.230,00

### Cenário 2: Teste de Edição

1. Editar um vencimento existente (alterar valor)
2. Recalcular salários
3. Verificar se os valores foram atualizados

### Cenário 3: Teste de Exclusão

1. Tentar excluir cargo com pessoas → Deve falhar
2. Excluir pessoa primeiro
3. Excluir cargo → Deve funcionar

## 11. Troubleshooting

### Problemas Comuns

1. **Erro 404**: Verifique se o WAR foi deployado corretamente
2. **Erro de conexão DB**: Verifique se o Docker está rodando
3. **Página em branco**: Verifique logs do servidor
4. **Erro JSF**: Verifique se todas as dependências estão no classpath
5. **Erro CDI (NoClassDefFoundError: javax/enterprise/context/spi/Contextual)**:
   - Certifique-se de que as dependências CDI estão no `pom.xml`:
     - `javax.enterprise:cdi-api:2.0` (sem scope provided)
     - `org.jboss.weld.servlet:weld-servlet-core:3.1.9.Final`
   - Verifique se `WEB-INF/beans.xml` está configurado para CDI 2.0
   - Recompile o projeto: `mvn clean package`
   - Para Tomcat 9+, uma implementação CDI completa é obrigatória

### Comandos de Diagnóstico

```bash
# Verificar se o banco está acessível
telnet localhost 5432

# Testar conexão Java
mvn compile exec:java -Dexec.mainClass="util.TesteConexao"

# Verificar portas em uso
netstat -an | findstr 8080
netstat -an | findstr 5432
```

## 12. Limpeza e Reset

### Resetar Banco de Dados

```bash
# Parar e remover dados
docker-compose down -v

# Reiniciar com dados limpos
docker-compose up -d
```

### Limpar Build

```bash
# Limpar artefatos Maven
mvn clean

# Remover WAR do servidor
rm -rf /caminho/para/tomcat/webapps/projeto-financeiro*
```

---

## Checklist de Teste ✅

- [ ] Banco de dados iniciado
- [ ] Tabelas criadas e populadas
- [ ] Aplicação compilada sem erros
- [ ] WAR deployado no servidor
- [ ] Página inicial acessível
- [ ] Sistema financeiro carregando
- [ ] CRUD de cargos funcionando
- [ ] CRUD de vencimentos funcionando
- [ ] CRUD de pessoas funcionando
- [ ] Cálculo de salários funcionando
- [ ] Filtros e paginação funcionando
- [ ] Validações funcionando
- [ ] Performance aceitável

Se todos os itens estiverem marcados, a aplicação está funcionando corretamente! 🎉