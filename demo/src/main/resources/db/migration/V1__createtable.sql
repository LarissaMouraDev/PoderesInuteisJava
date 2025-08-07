CREATE TABLE poder(
    id SERIAL PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    descricao TEXT,
    nivel_inutilidade INT CHECK (nivel_inutilidade >= 1 AND nivel_inutilidade <=5)
);

INSERT INTO poder (nome, descricao, nivel_inutilidade) VALUES
('Conversar com frutas', 'Consegue se comunicar com frutas, mas elas não respondem.', 5),
('Mudar de cor quando mente', 'Só útil em entrevistas de emprego.', 4),
('Suar refrigerante', 'No verão, até pode ser útil.', 3),
('Atração por pombos', 'Eles te seguem. Sempre.', 2),
('Falar todas as línguas extintas', 'Ninguém entende.', 1);
