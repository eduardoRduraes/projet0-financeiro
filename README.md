# Sistema Financeiro ESIG - Desafio Técnico

## Descrição do Projeto

Este é um sistema web desenvolvido em Java utilizando JSF (JavaServer Faces) para atender ao desafio técnico da ESIG Group. O sistema permite gerenciar pessoas, cargos, vencimentos e realizar cálculos de salários de forma consolidada.

## Funcionalidades Implementadas

### ✅ Requisitos Obrigatórios
- **Aplicação Web Java com JSF**: Interface moderna utilizando PrimeFaces
- **Tela de Listagem de Pessoas**: Exibe informações consolidadas da tabela `pessoa_salario_consolidado`
- **Cálculo de Salários**: Implementação do cálculo com opção para recalcular
- **Banco de Dados**: Suporte a PostgreSQL (principal) e MySQL (alternativo)
- **Estrutura de Tabelas**: Pessoa, Cargo, Vencimentos, Cargo_Vencimentos e Pessoa_Salario_Consolidado

### ✅ Diferenciais Implementados
- **Processamento Assíncrono**: Cálculo de salários em background
- **CRUD Completo**: Gerenciamento de Pessoas, Cargos e Vencimentos
- **Interface Moderna**: Layout responsivo com PrimeFaces
- **Estrutura para Relatórios**: Dependências JasperReports incluídas
- **Testes Unitários**: Estrutura preparada com JUnit

## Tecnologias Utilizadas

- **Java 8**
- **JSF 2.2** (JavaServer Faces)
- **PrimeFaces 8.0** (Componentes UI)
- **Hibernate 5.5** (ORM)
- **PostgreSQL** (Banco principal)
- **MySQL** (Banco alternativo)
- **Maven** (Gerenciamento de dependências)
- **JasperReports** (Para relatórios)
- **JUnit 4** (Testes unitários)

## Estrutura do Projeto

```
projeto-financeiro/
├── src/main/java/
│   ├── financeiro/           # Entidades e lógica de negócio
│   │   ├── Pessoa.java
│   │   ├── Cargo.java
│   │   ├── Vencimentos.java
│   │   ├── CargoVencimentos.java
│   │   ├── PessoaSalarioConsolidado.java
│   │   ├── FinanceiroDAO.java
│   │   ├── FinanceiroDAOHibernate.java
│   │   └── FinanceiroRN.java
│   ├── usuario/              # Sistema de usuários existente
│   ├── util/                 # Utilitários e configurações
│   └── web/                  # Managed Beans JSF
│       └── FinanceiroBean.java
├── src/main/resources/
│   ├── hibernate.cfg.xml     # Configuração do Hibernate
│   └── database_setup.sql    # Script de criação do banco
├── src/main/webapp/
│   ├── financeiro/
│   │   └── pessoas.xhtml     # Tela principal do sistema
│   ├── WEB-INF/
│   └── index.xhtml           # Página inicial
└── pom.xml                   # Dependências Maven
```

## Configuração do Ambiente

### Pré-requisitos

1. **Java 8** ou superior
2. **Maven 3.6** ou superior
3. **PostgreSQL 12** ou superior (recomendado)
4. **Servidor de aplicação** (Tomcat 9, WildFly, etc.)
5. **IDE** (IntelliJ IDEA, Eclipse, etc.)

### Configuração do Banco de Dados

#### PostgreSQL (Recomendado)

1. Instale o PostgreSQL
2. Crie o banco de dados:
   ```sql
   CREATE DATABASE projeto_financeiro;
   ```

3. Execute o script de criação das tabelas:
   ```bash
   psql -U postgres -d projeto_financeiro -f src/main/resources/database_setup.sql
   ```

4. Configure as credenciais no arquivo `hibernate.cfg.xml`:
   ```xml
   <property name="connection.url">jdbc:postgresql://localhost:5432/projeto_financeiro</property>
   <property name="connection.username">postgres</property>
   <property name="connection.password">sua_senha</property>
   ```

#### MySQL (Alternativo)

1. Para usar MySQL, descomente as configurações MySQL no `hibernate.cfg.xml`
2. Comente as configurações PostgreSQL
3. Adapte o script SQL se necessário

### Compilação e Execução

1. **Clone/baixe o projeto**

2. **Compile o projeto**:
   ```bash
   mvn clean compile
   ```

3. **Gere o WAR**:
   ```bash
   mvn clean package
   ```

4. **Deploy no servidor**:
   - Copie o arquivo `target/projeto-financeiro.war` para o diretório de deploy do seu servidor
   - Ou use o plugin Maven para deploy automático

5. **Acesse a aplicação**:
   ```
   http://localhost:8080/projeto-financeiro
   ```

## Como Usar o Sistema

### Página Inicial
- Acesse `http://localhost:8080/projeto-financeiro`
- Clique em "Sistema Financeiro" para acessar a funcionalidade principal

### Gestão de Dados
1. **Cargos**: Use o menu lateral ou botão "Gerenciar Cargos" para criar/editar cargos
2. **Vencimentos**: Gerencie os tipos de vencimentos (CRÉDITO/DÉBITO) e valores
3. **Pessoas**: Cadastre pessoas associando-as a cargos

### Cálculo de Salários
1. **Cálculo Síncrono**: Botão "Calcular Salários" - processamento imediato
2. **Cálculo Assíncrono**: Botão "Calcular (Assíncrono)" - processamento em background
3. **Visualização**: A tabela principal exibe os salários consolidados

### Funcionalidades da Interface
- **Filtros**: Use os filtros nas colunas da tabela para buscar dados específicos
- **Paginação**: Navegue pelos registros usando os controles de paginação
- **Ordenação**: Clique nos cabeçalhos das colunas para ordenar
- **CRUD**: Use os botões de ação para editar/excluir registros

## Lógica de Cálculo de Salários

O sistema calcula o salário de cada pessoa seguindo esta lógica:

1. **Busca a pessoa e seu cargo**
2. **Identifica todos os vencimentos associados ao cargo**
3. **Aplica a regra de cálculo**:
   - `CREDITO`: Soma ao salário
   - `DEBITO`: Subtrai do salário
4. **Salva o resultado na tabela `pessoa_salario_consolidado`**

### Exemplo de Cálculo
```
Pessoa: João Silva
Cargo: Desenvolvedor Java

Vencimentos do cargo:
+ Salário Base: R$ 3.500,00 (CREDITO)
+ Vale Alimentação: R$ 600,00 (CREDITO)
+ Vale Transporte: R$ 200,00 (CREDITO)
- INSS: R$ 350,00 (DEBITO)
- Desconto Plano: R$ 150,00 (DEBITO)

Salário Final: R$ 3.800,00
```

## Dados de Exemplo

O script `database_setup.sql` inclui dados de exemplo:
- **8 cargos** (Desenvolvedor, Analista, Gerente, etc.)
- **15 vencimentos** (salários, benefícios, descontos)
- **15 pessoas** distribuídas nos cargos
- **Relacionamentos** cargo-vencimentos pré-configurados

## Estrutura de Desenvolvimento

### Padrões Utilizados
- **DAO Pattern**: Separação da lógica de acesso a dados
- **Business Logic (RN)**: Regras de negócio centralizadas
- **MVC**: Model-View-Controller com JSF
- **Dependency Injection**: Através do JSF Managed Beans

### Tratamento de Erros
- **Validações**: Campos obrigatórios e regras de negócio
- **Exceções**: Tratamento centralizado com mensagens amigáveis
- **Transações**: Controle transacional no Hibernate

## Próximos Passos (Melhorias Futuras)

### Relatórios JasperReports
- Implementar relatório de pessoas e salários
- Exportação em PDF
- Gráficos de distribuição salarial

### Autenticação e Autorização
- Sistema de login integrado
- Controle de acesso por perfil
- Auditoria de operações

### Testes Automatizados
- Testes unitários para regras de negócio
- Testes de integração
- Testes de interface (Selenium)

### Performance
- Cache de consultas
- Otimização de queries
- Lazy loading otimizado

## Troubleshooting

### Problemas Comuns

1. **Erro de conexão com banco**:
   - Verifique se o PostgreSQL está rodando
   - Confirme as credenciais no `hibernate.cfg.xml`
   - Teste a conexão manualmente

2. **Tabelas não encontradas**:
   - Execute o script `database_setup.sql`
   - Verifique se o banco foi criado corretamente

3. **Erro de deploy**:
   - Verifique se todas as dependências foram baixadas
   - Confirme a versão do Java no servidor
   - Verifique os logs do servidor de aplicação

4. **Interface não carrega**:
   - Verifique se o PrimeFaces está no classpath
   - Confirme a configuração do JSF no `web.xml`

### Logs Úteis
- Habilite o SQL logging no Hibernate para debug
- Verifique os logs do servidor de aplicação
- Use o console do navegador para erros JavaScript

## Contato

Este projeto foi desenvolvido como parte do processo seletivo da ESIG Group.

Para dúvidas ou sugestões sobre a implementação, consulte a documentação do código ou os comentários inline.

---

**Desenvolvido com ❤️ para o desafio técnico ESIG Group**