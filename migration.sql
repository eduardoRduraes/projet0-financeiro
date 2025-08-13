-- Migration script for Docker PostgreSQL container
-- This script will be executed automatically when the container starts

-- Criação das tabelas
CREATE TABLE IF NOT EXISTS cargo (
    cargo_id SERIAL PRIMARY KEY,
    nome_cargo VARCHAR(100) NOT NULL
);

CREATE TABLE IF NOT EXISTS vencimentos (
    vencimento_id SERIAL PRIMARY KEY,
    descricao VARCHAR(100) NOT NULL,
    tipo VARCHAR(10) NOT NULL CHECK (tipo IN ('CREDITO', 'DEBITO')),
    valor DECIMAL(10,2) NOT NULL
);

CREATE TABLE IF NOT EXISTS pessoa (
    pessoa_id SERIAL PRIMARY KEY,
    nome_pessoa VARCHAR(100) NOT NULL,
    cargo_id INTEGER REFERENCES cargo(cargo_id)
);

CREATE TABLE IF NOT EXISTS cargo_vencimentos (
    id SERIAL PRIMARY KEY,
    cargo_id INTEGER NOT NULL REFERENCES cargo(cargo_id),
    vencimento_id INTEGER NOT NULL REFERENCES vencimentos(vencimento_id)
);

CREATE TABLE IF NOT EXISTS pessoa_salario_consolidado (
    pessoa_id INTEGER PRIMARY KEY,
    nome_pessoa VARCHAR(100) NOT NULL,
    nome_cargo VARCHAR(100) NOT NULL,
    salario DECIMAL(10,2) NOT NULL
);

-- Inserção de dados de exemplo
INSERT INTO cargo (nome_cargo) VALUES 
('Desenvolvedor Java'),
('Analista de Sistemas'),
('Gerente de Projetos'),
('Designer UX/UI'),
('Arquiteto de Software'),
('Testador QA'),
('DevOps Engineer'),
('Product Owner')
ON CONFLICT DO NOTHING;

INSERT INTO vencimentos (descricao, tipo, valor) VALUES 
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
('INSS', 'DEBITO', 350.00),
('IRRF', 'DEBITO', 450.00),
('Desconto Plano Saúde', 'DEBITO', 150.00),
('Desconto Atraso', 'DEBITO', 100.00),
('Empréstimo Consignado', 'DEBITO', 200.00)
ON CONFLICT DO NOTHING;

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
('Leonardo Dias', 7)
ON CONFLICT DO NOTHING;

-- Relacionamentos cargo-vencimentos
INSERT INTO cargo_vencimentos (cargo_id, vencimento_id) VALUES 
-- Desenvolvedor Java (cargo_id = 1)
(1, 1), (1, 5), (1, 6), (1, 7), (1, 11), (1, 13),
-- Analista de Sistemas (cargo_id = 2)
(2, 2), (2, 5), (2, 6), (2, 7), (2, 8), (2, 11), (2, 12), (2, 13),
-- Gerente de Projetos (cargo_id = 3)
(3, 4), (3, 5), (3, 6), (3, 7), (3, 8), (3, 11), (3, 12), (3, 13),
-- Designer UX/UI (cargo_id = 4)
(4, 2), (4, 5), (4, 6), (4, 7), (4, 11), (4, 12), (4, 13),
-- Arquiteto de Software (cargo_id = 5)
(5, 3), (5, 5), (5, 6), (5, 7), (5, 8), (5, 11), (5, 12), (5, 13),
-- Testador QA (cargo_id = 6)
(6, 2), (6, 5), (6, 6), (6, 7), (6, 10), (6, 11), (6, 12), (6, 13),
-- DevOps Engineer (cargo_id = 7)
(7, 3), (7, 5), (7, 6), (7, 7), (7, 8), (7, 9), (7, 11), (7, 12), (7, 13),
-- Product Owner (cargo_id = 8)
(8, 3), (8, 5), (8, 6), (8, 7), (8, 8), (8, 11), (8, 12), (8, 13)
ON CONFLICT DO NOTHING;

-- Log de sucesso
SELECT 'Migration completed successfully!' as status;