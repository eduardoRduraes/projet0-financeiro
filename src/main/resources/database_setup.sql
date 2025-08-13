-- Script para criação das tabelas e inserção de dados de exemplo
-- Sistema Financeiro ESIG
-- Banco de dados: PostgreSQL

-- Criação do banco de dados (execute separadamente se necessário)
-- CREATE DATABASE projeto_financeiro;

-- Conectar ao banco projeto_financeiro antes de executar os comandos abaixo

-- Tabela CARGO
CREATE TABLE IF NOT EXISTS cargo (
    cargo_id SERIAL PRIMARY KEY,
    nome_cargo VARCHAR(100) NOT NULL
);

-- Tabela VENCIMENTOS
CREATE TABLE IF NOT EXISTS vencimentos (
    vencimento_id SERIAL PRIMARY KEY,
    descricao VARCHAR(100) NOT NULL,
    tipo VARCHAR(10) NOT NULL CHECK (tipo IN ('CREDITO', 'DEBITO')),
    valor DECIMAL(10,2) NOT NULL
);

-- Tabela PESSOA
CREATE TABLE IF NOT EXISTS pessoa (
    pessoa_id SERIAL PRIMARY KEY,
    nome_pessoa VARCHAR(100) NOT NULL,
    cargo_id INTEGER REFERENCES cargo(cargo_id)
);

-- Tabela CARGO_VENCIMENTOS (relacionamento)
CREATE TABLE IF NOT EXISTS cargo_vencimentos (
    id SERIAL PRIMARY KEY,
    cargo_id INTEGER NOT NULL REFERENCES cargo(cargo_id),
    vencimento_id INTEGER NOT NULL REFERENCES vencimentos(vencimento_id)
);

-- Tabela PESSOA_SALARIO_CONSOLIDADO
CREATE TABLE IF NOT EXISTS pessoa_salario_consolidado (
    pessoa_id INTEGER PRIMARY KEY,
    nome_pessoa VARCHAR(100) NOT NULL,
    nome_cargo VARCHAR(100) NOT NULL,
    salario DECIMAL(10,2) NOT NULL
);

-- Inserção de dados de exemplo

-- Inserir cargos
INSERT INTO cargo (nome_cargo) VALUES 
('Desenvolvedor Java'),
('Analista de Sistemas'),
('Gerente de Projetos'),
('Designer UX/UI'),
('Arquiteto de Software'),
('Testador QA'),
('DevOps Engineer'),
('Product Owner');

-- Inserir vencimentos
INSERT INTO vencimentos (descricao, tipo, valor) VALUES 
-- Créditos (salários base e benefícios)
('Salário Base Junior', 'CREDITO', 3500.00),
('Salário Base Pleno', 'CREDITO', 6000.00),
('Salário Base Senior', 'CREDITO', 9000.00),
('Salário Base Gerente', 'CREDITO', 12000.00),
('Vale Alimentação', 'CREDITO', 600.00),
('Vale Transporte', 'CREDITO', 200.00),
('Plano de Saúde', 'CREDITO', 300.00),
('Bonus Performance', 'CREDITO', 1000.00),
('Adicional Noturno', 'CREDITO', 500.00),
('Horas Extras', 'CREDITO', 800.00),

-- Débitos (descontos)
('INSS', 'DEBITO', 350.00),
('IRRF', 'DEBITO', 450.00),
('Desconto Plano Saúde', 'DEBITO', 150.00),
('Desconto Atraso', 'DEBITO', 100.00),
('Empréstimo Consignado', 'DEBITO', 200.00);

-- Inserir pessoas
INSERT INTO pessoa (nome_pessoa, cargo_id) VALUES 
('João Silva Santos', 1),
('Maria Oliveira Costa', 2),
('Pedro Henrique Lima', 3),
('Ana Carolina Souza', 4),
('Carlos Eduardo Pereira', 5),
('Fernanda Rodrigues', 6),
('Ricardo Almeida', 7),
('Juliana Ferreira', 8),
('Bruno Martins', 1),
('Camila Barbosa', 2),
('Rafael Nascimento', 1),
('Larissa Gomes', 4),
('Thiago Ribeiro', 5),
('Patrícia Cardoso', 6),
('Leonardo Dias', 7);

-- Relacionar cargos com vencimentos

-- Desenvolvedor Java (cargo_id = 1) - Junior
INSERT INTO cargo_vencimentos (cargo_id, vencimento_id) VALUES 
(1, 1),  -- Salário Base Junior
(1, 5),  -- Vale Alimentação
(1, 6),  -- Vale Transporte
(1, 7),  -- Plano de Saúde
(1, 11), -- INSS
(1, 13); -- Desconto Plano Saúde

-- Analista de Sistemas (cargo_id = 2) - Pleno
INSERT INTO cargo_vencimentos (cargo_id, vencimento_id) VALUES 
(2, 2),  -- Salário Base Pleno
(2, 5),  -- Vale Alimentação
(2, 6),  -- Vale Transporte
(2, 7),  -- Plano de Saúde
(2, 8),  -- Bonus Performance
(2, 11), -- INSS
(2, 12), -- IRRF
(2, 13); -- Desconto Plano Saúde

-- Gerente de Projetos (cargo_id = 3) - Senior
INSERT INTO cargo_vencimentos (cargo_id, vencimento_id) VALUES 
(3, 4),  -- Salário Base Gerente
(3, 5),  -- Vale Alimentação
(3, 6),  -- Vale Transporte
(3, 7),  -- Plano de Saúde
(3, 8),  -- Bonus Performance
(3, 11), -- INSS
(3, 12), -- IRRF
(3, 13); -- Desconto Plano Saúde

-- Designer UX/UI (cargo_id = 4) - Pleno
INSERT INTO cargo_vencimentos (cargo_id, vencimento_id) VALUES 
(4, 2),  -- Salário Base Pleno
(4, 5),  -- Vale Alimentação
(4, 6),  -- Vale Transporte
(4, 7),  -- Plano de Saúde
(4, 11), -- INSS
(4, 12), -- IRRF
(4, 13); -- Desconto Plano Saúde

-- Arquiteto de Software (cargo_id = 5) - Senior
INSERT INTO cargo_vencimentos (cargo_id, vencimento_id) VALUES 
(5, 3),  -- Salário Base Senior
(5, 5),  -- Vale Alimentação
(5, 6),  -- Vale Transporte
(5, 7),  -- Plano de Saúde
(5, 8),  -- Bonus Performance
(5, 11), -- INSS
(5, 12), -- IRRF
(5, 13); -- Desconto Plano Saúde

-- Testador QA (cargo_id = 6) - Pleno
INSERT INTO cargo_vencimentos (cargo_id, vencimento_id) VALUES 
(6, 2),  -- Salário Base Pleno
(6, 5),  -- Vale Alimentação
(6, 6),  -- Vale Transporte
(6, 7),  -- Plano de Saúde
(6, 10), -- Horas Extras
(6, 11), -- INSS
(6, 12), -- IRRF
(6, 13); -- Desconto Plano Saúde

-- DevOps Engineer (cargo_id = 7) - Senior
INSERT INTO cargo_vencimentos (cargo_id, vencimento_id) VALUES 
(7, 3),  -- Salário Base Senior
(7, 5),  -- Vale Alimentação
(7, 6),  -- Vale Transporte
(7, 7),  -- Plano de Saúde
(7, 8),  -- Bonus Performance
(7, 9),  -- Adicional Noturno
(7, 11), -- INSS
(7, 12), -- IRRF
(7, 13); -- Desconto Plano Saúde

-- Product Owner (cargo_id = 8) - Senior
INSERT INTO cargo_vencimentos (cargo_id, vencimento_id) VALUES 
(8, 3),  -- Salário Base Senior
(8, 5),  -- Vale Alimentação
(8, 6),  -- Vale Transporte
(8, 7),  -- Plano de Saúde
(8, 8),  -- Bonus Performance
(8, 11), -- INSS
(8, 12), -- IRRF
(8, 13); -- Desconto Plano Saúde

-- Verificar os dados inseridos
SELECT 'Cargos cadastrados:' as info;
SELECT * FROM cargo;

SELECT 'Vencimentos cadastrados:' as info;
SELECT * FROM vencimentos ORDER BY tipo, descricao;

SELECT 'Pessoas cadastradas:' as info;
SELECT p.pessoa_id, p.nome_pessoa, c.nome_cargo 
FROM pessoa p 
JOIN cargo c ON p.cargo_id = c.cargo_id 
ORDER BY p.nome_pessoa;

SELECT 'Relacionamentos cargo-vencimentos:' as info;
SELECT c.nome_cargo, v.descricao, v.tipo, v.valor
FROM cargo_vencimentos cv
JOIN cargo c ON cv.cargo_id = c.cargo_id
JOIN vencimentos v ON cv.vencimento_id = v.vencimento_id
ORDER BY c.nome_cargo, v.tipo DESC, v.descricao;

-- Exemplo de cálculo manual de salário para verificação
SELECT 
    p.pessoa_id,
    p.nome_pessoa,
    c.nome_cargo,
    SUM(CASE WHEN v.tipo = 'CREDITO' THEN v.valor ELSE 0 END) as total_creditos,
    SUM(CASE WHEN v.tipo = 'DEBITO' THEN v.valor ELSE 0 END) as total_debitos,
    SUM(CASE WHEN v.tipo = 'CREDITO' THEN v.valor ELSE -v.valor END) as salario_liquido
FROM pessoa p
JOIN cargo c ON p.cargo_id = c.cargo_id
JOIN cargo_vencimentos cv ON c.cargo_id = cv.cargo_id
JOIN vencimentos v ON cv.vencimento_id = v.vencimento_id
GROUP BY p.pessoa_id, p.nome_pessoa, c.nome_cargo
ORDER BY p.nome_pessoa;

COMMIT;