# Configuração do Banco de Dados com Docker

Este projeto inclui configuração Docker para facilitar a execução do banco de dados PostgreSQL.

## Pré-requisitos

- Docker instalado
- Docker Compose instalado

## Como executar

### 1. Iniciar o banco de dados

```bash
docker-compose up -d
```

Este comando irá:
- Baixar a imagem PostgreSQL 13
- Criar um container com o banco `projeto_financeiro`
- Executar automaticamente o script de migração
- Criar todas as tabelas necessárias
- Inserir dados de exemplo

### 2. Verificar se o container está rodando

```bash
docker-compose ps
```

### 3. Verificar os logs do banco

```bash
docker-compose logs postgres
```

### 4. Conectar ao banco (opcional)

```bash
docker-compose exec postgres psql -U root -d projeto_financeiro
```

### 5. Parar o banco de dados

```bash
docker-compose down
```

### 6. Parar e remover volumes (limpar dados)

```bash
docker-compose down -v
```

## Configurações do Banco

- **Host**: localhost
- **Porta**: 5432
- **Banco**: projeto_financeiro
- **Usuário**: root
- **Senha**: postgres

## Estrutura dos Arquivos

- `docker-compose.yml`: Configuração do Docker Compose
- `migration.sql`: Script de migração com criação de tabelas e dados

## Dados de Exemplo

O script de migração inclui:
- 8 cargos (Desenvolvedor Java, Analista, Gerente, etc.)
- 15 tipos de vencimentos (salários, benefícios, descontos)
- 15 pessoas distribuídas nos cargos
- Relacionamentos cargo-vencimentos pré-configurados

## Troubleshooting

### Porta 5432 já está em uso

Se você já tem PostgreSQL instalado localmente:

1. Pare o PostgreSQL local:
   ```bash
   # Windows
   net stop postgresql-x64-13
   
   # Linux/Mac
   sudo systemctl stop postgresql
   ```

2. Ou altere a porta no `docker-compose.yml`:
   ```yaml
   ports:
     - "5433:5432"  # Usar porta 5433 no host
   ```

### Erro de permissão no volume

Se houver erro de permissão:

```bash
docker-compose down -v
docker volume prune
docker-compose up -d
```

### Verificar se as tabelas foram criadas

```bash
docker-compose exec postgres psql -U root -d projeto_financeiro -c "\dt"
```

### Ver dados inseridos

```bash
# Ver cargos
docker-compose exec postgres psql -U root -d projeto_financeiro -c "SELECT * FROM cargo;"

# Ver pessoas
docker-compose exec postgres psql -U root -d projeto_financeiro -c "SELECT p.nome_pessoa, c.nome_cargo FROM pessoa p JOIN cargo c ON p.cargo_id = c.cargo_id;"
```

## Integração com a Aplicação

Após iniciar o banco com Docker, a aplicação Java deve conectar automaticamente usando as configurações do `hibernate.cfg.xml`:

```xml
<property name="connection.url">jdbc:postgresql://localhost:5432/projeto_financeiro</property>
<property name="connection.username">root</property>
<property name="connection.password">postgres</property>
```

## Comandos Úteis

```bash
# Reiniciar apenas o banco
docker-compose restart postgres

# Ver logs em tempo real
docker-compose logs -f postgres

# Executar comando SQL direto
docker-compose exec postgres psql -U root -d projeto_financeiro -c "SELECT COUNT(*) FROM pessoa;"

# Backup do banco
docker-compose exec postgres pg_dump -U root projeto_financeiro > backup.sql

# Restaurar backup
docker-compose exec -T postgres psql -U root -d projeto_financeiro < backup.sql
```