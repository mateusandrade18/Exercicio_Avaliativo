CREATE DATABASE IF NOT EXISTS campeonato_robos;

USE campeonato_robos;

CREATE TABLE IF NOT EXISTS robo (
    codigo INT PRIMARY KEY CHECK (codigo > 0),
    nome VARCHAR(255) NOT NULL CHECK (CHAR_LENGTH(TRIM(nome)) > 0),
    ataque INT NOT NULL CHECK (ataque BETWEEN 10 AND 30),
    defesa INT NOT NULL CHECK (defesa BETWEEN 0 AND 20),
    energia INT NOT NULL CHECK (energia BETWEEN 0 AND 100),
    vitorias INT NOT NULL CHECK (vitorias >= 0),
    derrotas INT NOT NULL CHECK (derrotas >= 0),
    empates INT NOT NULL CHECK (empates >= 0),
    pontos INT NOT NULL CHECK (pontos >= 0),
    tipo VARCHAR(12) NOT NULL CHECK (
        tipo IN ('Ofensivo', 'Defensivo', 'Equilibrado')
    )
) ENGINE=InnoDB;

select *from robo;