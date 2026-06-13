-- ==========================================================
-- Script de criação do banco de dados - Agência de Viagens
-- Execute antes de iniciar a aplicação pela primeira vez
-- ==========================================================

-- Criar banco de dados (se não existir)
CREATE DATABASE agencia_viagens;

-- Conectar ao banco
\c agencia_viagens;

-- As tabelas são criadas automaticamente pelo Hibernate (ddl-auto=update)
-- Este script serve apenas como referência da estrutura esperada

-- Tabela de usuários (gerenciada pelo Spring Security)
-- CREATE TABLE usuarios (
--     id BIGSERIAL PRIMARY KEY,
--     nome VARCHAR(255) NOT NULL,
--     email VARCHAR(255) UNIQUE NOT NULL,
--     senha VARCHAR(255) NOT NULL,
--     perfil VARCHAR(50) NOT NULL,  -- ROLE_ADMIN, ROLE_FUNCIONARIO, ROLE_CLIENTE
--     ativo BOOLEAN NOT NULL DEFAULT TRUE
-- );

-- Tabela de destinos
-- CREATE TABLE destinos (
--     id BIGSERIAL PRIMARY KEY,
--     nome VARCHAR(255) NOT NULL,
--     pais VARCHAR(255) NOT NULL,
--     descricao TEXT,
--     temperatura_media DOUBLE PRECISION,
--     ativo BOOLEAN NOT NULL DEFAULT TRUE
-- );

-- Tabela de hoteis
-- CREATE TABLE hoteis (
--     id BIGSERIAL PRIMARY KEY,
--     nome VARCHAR(255) NOT NULL,
--     destino_id BIGINT REFERENCES destinos(id),
--     estrelas INTEGER,
--     preco_por_noite DOUBLE PRECISION,
--     quartos_disponiveis INTEGER,
--     ativo BOOLEAN NOT NULL DEFAULT TRUE
-- );

-- Tabela de pacotes de viagem
-- CREATE TABLE pacotes_viagem (
--     id BIGSERIAL PRIMARY KEY,
--     nome VARCHAR(255) NOT NULL,
--     destino_id BIGINT REFERENCES destinos(id),
--     hotel_id BIGINT REFERENCES hoteis(id),
--     data_partida DATE,
--     data_retorno DATE,
--     preco DOUBLE PRECISION,
--     vagas_disponiveis INTEGER,
--     descricao TEXT,
--     ativo BOOLEAN NOT NULL DEFAULT TRUE
-- );

-- Tabela de atividades turísticas
-- CREATE TABLE atividades_turisticas (
--     id BIGSERIAL PRIMARY KEY,
--     nome VARCHAR(255) NOT NULL,
--     destino_id BIGINT REFERENCES destinos(id),
--     descricao TEXT,
--     preco DOUBLE PRECISION,
--     duracao_horas INTEGER,
--     ativo BOOLEAN NOT NULL DEFAULT TRUE
-- );
