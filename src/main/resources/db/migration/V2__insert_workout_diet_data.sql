-- =========================================
-- Script de População de Dados Iniciais
-- Módulo: Workout e Diet
-- Versão: 1.0
-- =========================================
-- Este script é idempotente e pode ser executado múltiplas vezes
-- sem duplicar dados.

-- ==========================================
-- EXERCÍCIOS PADRÃO (70 exercícios)
-- ==========================================

-- Peitoral (10 exercícios)
INSERT INTO exercicios (id, nome, musculo_alvo, musculo_secundario, equipamento, observacoes, padrao, criado_em)
SELECT gen_random_uuid(), 'Supino Reto', 'Peitoral', 'Tríceps', 'Barra', 'Manter escápulas retraídas', true, CURRENT_TIMESTAMP
WHERE NOT EXISTS (SELECT 1 FROM exercicios WHERE nome = 'Supino Reto' AND padrao = true);

INSERT INTO exercicios (id, nome, musculo_alvo, musculo_secundario, equipamento, observacoes, padrao, criado_em)
SELECT gen_random_uuid(), 'Supino Inclinado', 'Peitoral Superior', 'Tríceps', 'Barra', 'Banco a 30-45 graus', true, CURRENT_TIMESTAMP
WHERE NOT EXISTS (SELECT 1 FROM exercicios WHERE nome = 'Supino Inclinado' AND padrao = true);

INSERT INTO exercicios (id, nome, musculo_alvo, musculo_secundario, equipamento, observacoes, padrao, criado_em)
SELECT gen_random_uuid(), 'Supino Declinado', 'Peitoral Inferior', 'Tríceps', 'Barra', 'Banco a -15 graus', true, CURRENT_TIMESTAMP
WHERE NOT EXISTS (SELECT 1 FROM exercicios WHERE nome = 'Supino Declinado' AND padrao = true);

INSERT INTO exercicios (id, nome, musculo_alvo, musculo_secundario, equipamento, observacoes, padrao, criado_em)
SELECT gen_random_uuid(), 'Crucifixo Reto', 'Peitoral', NULL, 'Halteres', 'Leve flexão dos cotovelos', true, CURRENT_TIMESTAMP
WHERE NOT EXISTS (SELECT 1 FROM exercicios WHERE nome = 'Crucifixo Reto' AND padrao = true);

INSERT INTO exercicios (id, nome, musculo_alvo, musculo_secundario, equipamento, observacoes, padrao, criado_em)
SELECT gen_random_uuid(), 'Crucifixo Inclinado', 'Peitoral Superior', NULL, 'Halteres', 'Banco a 30-45 graus', true, CURRENT_TIMESTAMP
WHERE NOT EXISTS (SELECT 1 FROM exercicios WHERE nome = 'Crucifixo Inclinado' AND padrao = true);

INSERT INTO exercicios (id, nome, musculo_alvo, musculo_secundario, equipamento, observacoes, padrao, criado_em)
SELECT gen_random_uuid(), 'Flexão de Braço', 'Peitoral', 'Tríceps', 'Peso Corporal', 'Corpo alinhado em prancha', true, CURRENT_TIMESTAMP
WHERE NOT EXISTS (SELECT 1 FROM exercicios WHERE nome = 'Flexão de Braço' AND padrao = true);

INSERT INTO exercicios (id, nome, musculo_alvo, musculo_secundario, equipamento, observacoes, padrao, criado_em)
SELECT gen_random_uuid(), 'Peck Deck', 'Peitoral', NULL, 'Máquina', 'Movimento controlado', true, CURRENT_TIMESTAMP
WHERE NOT EXISTS (SELECT 1 FROM exercicios WHERE nome = 'Peck Deck' AND padrao = true);

INSERT INTO exercicios (id, nome, musculo_alvo, musculo_secundario, equipamento, observacoes, padrao, criado_em)
SELECT gen_random_uuid(), 'Crossover', 'Peitoral', NULL, 'Cabo', 'Cruzamento no centro', true, CURRENT_TIMESTAMP
WHERE NOT EXISTS (SELECT 1 FROM exercicios WHERE nome = 'Crossover' AND padrao = true);

INSERT INTO exercicios (id, nome, musculo_alvo, musculo_secundario, equipamento, observacoes, padrao, criado_em)
SELECT gen_random_uuid(), 'Supino com Halteres', 'Peitoral', 'Tríceps', 'Halteres', 'Maior amplitude de movimento', true, CURRENT_TIMESTAMP
WHERE NOT EXISTS (SELECT 1 FROM exercicios WHERE nome = 'Supino com Halteres' AND padrao = true);

INSERT INTO exercicios (id, nome, musculo_alvo, musculo_secundario, equipamento, observacoes, padrao, criado_em)
SELECT gen_random_uuid(), 'Pullover', 'Peitoral', 'Dorsal', 'Halter', 'Respiração controlada', true, CURRENT_TIMESTAMP
WHERE NOT EXISTS (SELECT 1 FROM exercicios WHERE nome = 'Pullover' AND padrao = true);

-- Costas (10 exercícios)
INSERT INTO exercicios (id, nome, musculo_alvo, musculo_secundario, equipamento, observacoes, padrao, criado_em)
SELECT gen_random_uuid(), 'Barra Fixa', 'Dorsal', 'Bíceps', 'Barra', 'Pegada pronada', true, CURRENT_TIMESTAMP
WHERE NOT EXISTS (SELECT 1 FROM exercicios WHERE nome = 'Barra Fixa' AND padrao = true);

INSERT INTO exercicios (id, nome, musculo_alvo, musculo_secundario, equipamento, observacoes, padrao, criado_em)
SELECT gen_random_uuid(), 'Puxada Frontal', 'Dorsal', 'Bíceps', 'Cabo', 'Puxar até o peito', true, CURRENT_TIMESTAMP
WHERE NOT EXISTS (SELECT 1 FROM exercicios WHERE nome = 'Puxada Frontal' AND padrao = true);

INSERT INTO exercicios (id, nome, musculo_alvo, musculo_secundario, equipamento, observacoes, padrao, criado_em)
SELECT gen_random_uuid(), 'Remada Curvada', 'Dorsal', 'Trapézio', 'Barra', 'Costas retas, 45 graus', true, CURRENT_TIMESTAMP
WHERE NOT EXISTS (SELECT 1 FROM exercicios WHERE nome = 'Remada Curvada' AND padrao = true);

INSERT INTO exercicios (id, nome, musculo_alvo, musculo_secundario, equipamento, observacoes, padrao, criado_em)
SELECT gen_random_uuid(), 'Remada Unilateral', 'Dorsal', 'Trapézio', 'Halter', 'Apoio em banco', true, CURRENT_TIMESTAMP
WHERE NOT EXISTS (SELECT 1 FROM exercicios WHERE nome = 'Remada Unilateral' AND padrao = true);

INSERT INTO exercicios (id, nome, musculo_alvo, musculo_secundario, equipamento, observacoes, padrao, criado_em)
SELECT gen_random_uuid(), 'Remada Baixa', 'Dorsal', 'Lombar', 'Cabo', 'Puxar até o abdômen', true, CURRENT_TIMESTAMP
WHERE NOT EXISTS (SELECT 1 FROM exercicios WHERE nome = 'Remada Baixa' AND padrao = true);

INSERT INTO exercicios (id, nome, musculo_alvo, musculo_secundario, equipamento, observacoes, padrao, criado_em)
SELECT gen_random_uuid(), 'Levantamento Terra', 'Lombar', 'Posterior', 'Barra', 'Costas retas sempre', true, CURRENT_TIMESTAMP
WHERE NOT EXISTS (SELECT 1 FROM exercicios WHERE nome = 'Levantamento Terra' AND padrao = true);

INSERT INTO exercicios (id, nome, musculo_alvo, musculo_secundario, equipamento, observacoes, padrao, criado_em)
SELECT gen_random_uuid(), 'Hiperextensão', 'Lombar', 'Glúteos', 'Banco Romano', 'Movimento controlado', true, CURRENT_TIMESTAMP
WHERE NOT EXISTS (SELECT 1 FROM exercicios WHERE nome = 'Hiperextensão' AND padrao = true);

INSERT INTO exercicios (id, nome, musculo_alvo, musculo_secundario, equipamento, observacoes, padrao, criado_em)
SELECT gen_random_uuid(), 'Encolhimento com Barra', 'Trapézio', NULL, 'Barra', 'Elevar ombros verticalmente', true, CURRENT_TIMESTAMP
WHERE NOT EXISTS (SELECT 1 FROM exercicios WHERE nome = 'Encolhimento com Barra' AND padrao = true);

INSERT INTO exercicios (id, nome, musculo_alvo, musculo_secundario, equipamento, observacoes, padrao, criado_em)
SELECT gen_random_uuid(), 'Encolhimento com Halteres', 'Trapézio', NULL, 'Halteres', 'Movimento vertical', true, CURRENT_TIMESTAMP
WHERE NOT EXISTS (SELECT 1 FROM exercicios WHERE nome = 'Encolhimento com Halteres' AND padrao = true);

INSERT INTO exercicios (id, nome, musculo_alvo, musculo_secundario, equipamento, observacoes, padrao, criado_em)
SELECT gen_random_uuid(), 'Pulldown Pegada Aberta', 'Dorsal', 'Bíceps', 'Cabo', 'Pegada larga pronada', true, CURRENT_TIMESTAMP
WHERE NOT EXISTS (SELECT 1 FROM exercicios WHERE nome = 'Pulldown Pegada Aberta' AND padrao = true);

-- Pernas (15 exercícios)
INSERT INTO exercicios (id, nome, musculo_alvo, musculo_secundario, equipamento, observacoes, padrao, criado_em)
SELECT gen_random_uuid(), 'Agachamento Livre', 'Quadríceps', 'Glúteos', 'Barra', 'Descer até 90 graus', true, CURRENT_TIMESTAMP
WHERE NOT EXISTS (SELECT 1 FROM exercicios WHERE nome = 'Agachamento Livre' AND padrao = true);

INSERT INTO exercicios (id, nome, musculo_alvo, musculo_secundario, equipamento, observacoes, padrao, criado_em)
SELECT gen_random_uuid(), 'Leg Press 45', 'Quadríceps', 'Glúteos', 'Máquina', 'Pés na largura dos ombros', true, CURRENT_TIMESTAMP
WHERE NOT EXISTS (SELECT 1 FROM exercicios WHERE nome = 'Leg Press 45' AND padrao = true);

INSERT INTO exercicios (id, nome, musculo_alvo, musculo_secundario, equipamento, observacoes, padrao, criado_em)
SELECT gen_random_uuid(), 'Cadeira Extensora', 'Quadríceps', NULL, 'Máquina', 'Extensão completa controlada', true, CURRENT_TIMESTAMP
WHERE NOT EXISTS (SELECT 1 FROM exercicios WHERE nome = 'Cadeira Extensora' AND padrao = true);

INSERT INTO exercicios (id, nome, musculo_alvo, musculo_secundario, equipamento, observacoes, padrao, criado_em)
SELECT gen_random_uuid(), 'Mesa Flexora', 'Posterior', NULL, 'Máquina', 'Flexão completa dos joelhos', true, CURRENT_TIMESTAMP
WHERE NOT EXISTS (SELECT 1 FROM exercicios WHERE nome = 'Mesa Flexora' AND padrao = true);

INSERT INTO exercicios (id, nome, musculo_alvo, musculo_secundario, equipamento, observacoes, padrao, criado_em)
SELECT gen_random_uuid(), 'Stiff', 'Posterior', 'Lombar', 'Barra', 'Pernas semi-flexionadas', true, CURRENT_TIMESTAMP
WHERE NOT EXISTS (SELECT 1 FROM exercicios WHERE nome = 'Stiff' AND padrao = true);

INSERT INTO exercicios (id, nome, musculo_alvo, musculo_secundario, equipamento, observacoes, padrao, criado_em)
SELECT gen_random_uuid(), 'Afundo', 'Quadríceps', 'Glúteos', 'Halteres', 'Passos largos', true, CURRENT_TIMESTAMP
WHERE NOT EXISTS (SELECT 1 FROM exercicios WHERE nome = 'Afundo' AND padrao = true);

INSERT INTO exercicios (id, nome, musculo_alvo, musculo_secundario, equipamento, observacoes, padrao, criado_em)
SELECT gen_random_uuid(), 'Afundo Búlgaro', 'Quadríceps', 'Glúteos', 'Halteres', 'Pé traseiro elevado', true, CURRENT_TIMESTAMP
WHERE NOT EXISTS (SELECT 1 FROM exercicios WHERE nome = 'Afundo Búlgaro' AND padrao = true);

INSERT INTO exercicios (id, nome, musculo_alvo, musculo_secundario, equipamento, observacoes, padrao, criado_em)
SELECT gen_random_uuid(), 'Agachamento Sumô', 'Quadríceps', 'Adutores', 'Barra', 'Pés afastados', true, CURRENT_TIMESTAMP
WHERE NOT EXISTS (SELECT 1 FROM exercicios WHERE nome = 'Agachamento Sumô' AND padrao = true);

INSERT INTO exercicios (id, nome, musculo_alvo, musculo_secundario, equipamento, observacoes, padrao, criado_em)
SELECT gen_random_uuid(), 'Cadeira Abdutora', 'Glúteo Médio', NULL, 'Máquina', 'Movimento controlado', true, CURRENT_TIMESTAMP
WHERE NOT EXISTS (SELECT 1 FROM exercicios WHERE nome = 'Cadeira Abdutora' AND padrao = true);

INSERT INTO exercicios (id, nome, musculo_alvo, musculo_secundario, equipamento, observacoes, padrao, criado_em)
SELECT gen_random_uuid(), 'Cadeira Adutora', 'Adutores', NULL, 'Máquina', 'Movimento controlado', true, CURRENT_TIMESTAMP
WHERE NOT EXISTS (SELECT 1 FROM exercicios WHERE nome = 'Cadeira Adutora' AND padrao = true);

INSERT INTO exercicios (id, nome, musculo_alvo, musculo_secundario, equipamento, observacoes, padrao, criado_em)
SELECT gen_random_uuid(), 'Panturrilha em Pé', 'Panturrilha', NULL, 'Máquina', 'Amplitude completa', true, CURRENT_TIMESTAMP
WHERE NOT EXISTS (SELECT 1 FROM exercicios WHERE nome = 'Panturrilha em Pé' AND padrao = true);

INSERT INTO exercicios (id, nome, musculo_alvo, musculo_secundario, equipamento, observacoes, padrao, criado_em)
SELECT gen_random_uuid(), 'Panturrilha Sentado', 'Panturrilha', NULL, 'Máquina', 'Foco no sóleo', true, CURRENT_TIMESTAMP
WHERE NOT EXISTS (SELECT 1 FROM exercicios WHERE nome = 'Panturrilha Sentado' AND padrao = true);

INSERT INTO exercicios (id, nome, musculo_alvo, musculo_secundario, equipamento, observacoes, padrao, criado_em)
SELECT gen_random_uuid(), 'Avanço', 'Quadríceps', 'Glúteos', 'Halteres', 'Passadas alternadas', true, CURRENT_TIMESTAMP
WHERE NOT EXISTS (SELECT 1 FROM exercicios WHERE nome = 'Avanço' AND padrao = true);

INSERT INTO exercicios (id, nome, musculo_alvo, musculo_secundario, equipamento, observacoes, padrao, criado_em)
SELECT gen_random_uuid(), 'Hack Machine', 'Quadríceps', 'Glúteos', 'Máquina', 'Postura ereta', true, CURRENT_TIMESTAMP
WHERE NOT EXISTS (SELECT 1 FROM exercicios WHERE nome = 'Hack Machine' AND padrao = true);

INSERT INTO exercicios (id, nome, musculo_alvo, musculo_secundario, equipamento, observacoes, padrao, criado_em)
SELECT gen_random_uuid(), 'Agachamento Frontal', 'Quadríceps', 'Core', 'Barra', 'Barra na frente do corpo', true, CURRENT_TIMESTAMP
WHERE NOT EXISTS (SELECT 1 FROM exercicios WHERE nome = 'Agachamento Frontal' AND padrao = true);

-- Ombros (10 exercícios)
INSERT INTO exercicios (id, nome, musculo_alvo, musculo_secundario, equipamento, observacoes, padrao, criado_em)
SELECT gen_random_uuid(), 'Desenvolvimento com Barra', 'Deltoide', 'Tríceps', 'Barra', 'Sentado ou em pé', true, CURRENT_TIMESTAMP
WHERE NOT EXISTS (SELECT 1 FROM exercicios WHERE nome = 'Desenvolvimento com Barra' AND padrao = true);

INSERT INTO exercicios (id, nome, musculo_alvo, musculo_secundario, equipamento, observacoes, padrao, criado_em)
SELECT gen_random_uuid(), 'Desenvolvimento com Halteres', 'Deltoide', 'Tríceps', 'Halteres', 'Maior amplitude', true, CURRENT_TIMESTAMP
WHERE NOT EXISTS (SELECT 1 FROM exercicios WHERE nome = 'Desenvolvimento com Halteres' AND padrao = true);

INSERT INTO exercicios (id, nome, musculo_alvo, musculo_secundario, equipamento, observacoes, padrao, criado_em)
SELECT gen_random_uuid(), 'Elevação Lateral', 'Deltoide Lateral', NULL, 'Halteres', 'Até altura dos ombros', true, CURRENT_TIMESTAMP
WHERE NOT EXISTS (SELECT 1 FROM exercicios WHERE nome = 'Elevação Lateral' AND padrao = true);

INSERT INTO exercicios (id, nome, musculo_alvo, musculo_secundario, equipamento, observacoes, padrao, criado_em)
SELECT gen_random_uuid(), 'Elevação Frontal', 'Deltoide Anterior', NULL, 'Halter', 'Alternado ou simultâneo', true, CURRENT_TIMESTAMP
WHERE NOT EXISTS (SELECT 1 FROM exercicios WHERE nome = 'Elevação Frontal' AND padrao = true);

INSERT INTO exercicios (id, nome, musculo_alvo, musculo_secundario, equipamento, observacoes, padrao, criado_em)
SELECT gen_random_uuid(), 'Crucifixo Inverso', 'Deltoide Posterior', 'Trapézio', 'Halteres', 'Inclinado no banco', true, CURRENT_TIMESTAMP
WHERE NOT EXISTS (SELECT 1 FROM exercicios WHERE nome = 'Crucifixo Inverso' AND padrao = true);

INSERT INTO exercicios (id, nome, musculo_alvo, musculo_secundario, equipamento, observacoes, padrao, criado_em)
SELECT gen_random_uuid(), 'Remada Alta', 'Deltoide', 'Trapézio', 'Barra', 'Puxar até o queixo', true, CURRENT_TIMESTAMP
WHERE NOT EXISTS (SELECT 1 FROM exercicios WHERE nome = 'Remada Alta' AND padrao = true);

INSERT INTO exercicios (id, nome, musculo_alvo, musculo_secundario, equipamento, observacoes, padrao, criado_em)
SELECT gen_random_uuid(), 'Arnold Press', 'Deltoide', 'Tríceps', 'Halteres', 'Rotação durante movimento', true, CURRENT_TIMESTAMP
WHERE NOT EXISTS (SELECT 1 FROM exercicios WHERE nome = 'Arnold Press' AND padrao = true);

INSERT INTO exercicios (id, nome, musculo_alvo, musculo_secundario, equipamento, observacoes, padrao, criado_em)
SELECT gen_random_uuid(), 'Elevação Lateral com Cabo', 'Deltoide Lateral', NULL, 'Cabo', 'Tensão constante', true, CURRENT_TIMESTAMP
WHERE NOT EXISTS (SELECT 1 FROM exercicios WHERE nome = 'Elevação Lateral com Cabo' AND padrao = true);

INSERT INTO exercicios (id, nome, musculo_alvo, musculo_secundario, equipamento, observacoes, padrao, criado_em)
SELECT gen_random_uuid(), 'Face Pull', 'Deltoide Posterior', 'Trapézio', 'Cabo', 'Puxar para o rosto', true, CURRENT_TIMESTAMP
WHERE NOT EXISTS (SELECT 1 FROM exercicios WHERE nome = 'Face Pull' AND padrao = true);

INSERT INTO exercicios (id, nome, musculo_alvo, musculo_secundario, equipamento, observacoes, padrao, criado_em)
SELECT gen_random_uuid(), 'Desenvolvimento Militar', 'Deltoide', 'Tríceps', 'Barra', 'Em pé, barra pela frente', true, CURRENT_TIMESTAMP
WHERE NOT EXISTS (SELECT 1 FROM exercicios WHERE nome = 'Desenvolvimento Militar' AND padrao = true);

-- Bíceps (8 exercícios)
INSERT INTO exercicios (id, nome, musculo_alvo, musculo_secundario, equipamento, observacoes, padrao, criado_em)
SELECT gen_random_uuid(), 'Rosca Direta com Barra', 'Bíceps', NULL, 'Barra', 'Cotovelos fixos', true, CURRENT_TIMESTAMP
WHERE NOT EXISTS (SELECT 1 FROM exercicios WHERE nome = 'Rosca Direta com Barra' AND padrao = true);

INSERT INTO exercicios (id, nome, musculo_alvo, musculo_secundario, equipamento, observacoes, padrao, criado_em)
SELECT gen_random_uuid(), 'Rosca Alternada', 'Bíceps', NULL, 'Halteres', 'Supinação no topo', true, CURRENT_TIMESTAMP
WHERE NOT EXISTS (SELECT 1 FROM exercicios WHERE nome = 'Rosca Alternada' AND padrao = true);

INSERT INTO exercicios (id, nome, musculo_alvo, musculo_secundario, equipamento, observacoes, padrao, criado_em)
SELECT gen_random_uuid(), 'Rosca Martelo', 'Bíceps', 'Braquial', 'Halteres', 'Pegada neutra', true, CURRENT_TIMESTAMP
WHERE NOT EXISTS (SELECT 1 FROM exercicios WHERE nome = 'Rosca Martelo' AND padrao = true);

INSERT INTO exercicios (id, nome, musculo_alvo, musculo_secundario, equipamento, observacoes, padrao, criado_em)
SELECT gen_random_uuid(), 'Rosca Scott', 'Bíceps', NULL, 'Barra W', 'No banco Scott', true, CURRENT_TIMESTAMP
WHERE NOT EXISTS (SELECT 1 FROM exercicios WHERE nome = 'Rosca Scott' AND padrao = true);

INSERT INTO exercicios (id, nome, musculo_alvo, musculo_secundario, equipamento, observacoes, padrao, criado_em)
SELECT gen_random_uuid(), 'Rosca Concentrada', 'Bíceps', NULL, 'Halter', 'Sentado, apoio no joelho', true, CURRENT_TIMESTAMP
WHERE NOT EXISTS (SELECT 1 FROM exercicios WHERE nome = 'Rosca Concentrada' AND padrao = true);

INSERT INTO exercicios (id, nome, musculo_alvo, musculo_secundario, equipamento, observacoes, padrao, criado_em)
SELECT gen_random_uuid(), 'Rosca no Cabo', 'Bíceps', NULL, 'Cabo', 'Tensão constante', true, CURRENT_TIMESTAMP
WHERE NOT EXISTS (SELECT 1 FROM exercicios WHERE nome = 'Rosca no Cabo' AND padrao = true);

INSERT INTO exercicios (id, nome, musculo_alvo, musculo_secundario, equipamento, observacoes, padrao, criado_em)
SELECT gen_random_uuid(), 'Rosca Inversa', 'Bíceps', 'Antebraço', 'Barra', 'Pegada pronada', true, CURRENT_TIMESTAMP
WHERE NOT EXISTS (SELECT 1 FROM exercicios WHERE nome = 'Rosca Inversa' AND padrao = true);

INSERT INTO exercicios (id, nome, musculo_alvo, musculo_secundario, equipamento, observacoes, padrao, criado_em)
SELECT gen_random_uuid(), 'Rosca 21', 'Bíceps', NULL, 'Barra', '7 reps inferior + 7 superior + 7 completas', true, CURRENT_TIMESTAMP
WHERE NOT EXISTS (SELECT 1 FROM exercicios WHERE nome = 'Rosca 21' AND padrao = true);

-- Tríceps (8 exercícios)
INSERT INTO exercicios (id, nome, musculo_alvo, musculo_secundario, equipamento, observacoes, padrao, criado_em)
SELECT gen_random_uuid(), 'Tríceps Testa', 'Tríceps', NULL, 'Barra W', 'Deitado, barra até testa', true, CURRENT_TIMESTAMP
WHERE NOT EXISTS (SELECT 1 FROM exercicios WHERE nome = 'Tríceps Testa' AND padrao = true);

INSERT INTO exercicios (id, nome, musculo_alvo, musculo_secundario, equipamento, observacoes, padrao, criado_em)
SELECT gen_random_uuid(), 'Tríceps Francês', 'Tríceps', NULL, 'Halter', 'Sentado ou em pé', true, CURRENT_TIMESTAMP
WHERE NOT EXISTS (SELECT 1 FROM exercicios WHERE nome = 'Tríceps Francês' AND padrao = true);

INSERT INTO exercicios (id, nome, musculo_alvo, musculo_secundario, equipamento, observacoes, padrao, criado_em)
SELECT gen_random_uuid(), 'Tríceps Pulley', 'Tríceps', NULL, 'Cabo', 'Barra reta ou corda', true, CURRENT_TIMESTAMP
WHERE NOT EXISTS (SELECT 1 FROM exercicios WHERE nome = 'Tríceps Pulley' AND padrao = true);

INSERT INTO exercicios (id, nome, musculo_alvo, musculo_secundario, equipamento, observacoes, padrao, criado_em)
SELECT gen_random_uuid(), 'Mergulho no Banco', 'Tríceps', 'Peitoral', 'Banco', 'Pés elevados', true, CURRENT_TIMESTAMP
WHERE NOT EXISTS (SELECT 1 FROM exercicios WHERE nome = 'Mergulho no Banco' AND padrao = true);

INSERT INTO exercicios (id, nome, musculo_alvo, musculo_secundario, equipamento, observacoes, padrao, criado_em)
SELECT gen_random_uuid(), 'Mergulho em Paralelas', 'Tríceps', 'Peitoral', 'Paralelas', 'Corpo inclinado', true, CURRENT_TIMESTAMP
WHERE NOT EXISTS (SELECT 1 FROM exercicios WHERE nome = 'Mergulho em Paralelas' AND padrao = true);

INSERT INTO exercicios (id, nome, musculo_alvo, musculo_secundario, equipamento, observacoes, padrao, criado_em)
SELECT gen_random_uuid(), 'Kickback', 'Tríceps', NULL, 'Halteres', 'Tronco paralelo ao chão', true, CURRENT_TIMESTAMP
WHERE NOT EXISTS (SELECT 1 FROM exercicios WHERE nome = 'Kickback' AND padrao = true);

INSERT INTO exercicios (id, nome, musculo_alvo, musculo_secundario, equipamento, observacoes, padrao, criado_em)
SELECT gen_random_uuid(), 'Tríceps Corda', 'Tríceps', NULL, 'Cabo', 'Abrir corda na parte inferior', true, CURRENT_TIMESTAMP
WHERE NOT EXISTS (SELECT 1 FROM exercicios WHERE nome = 'Tríceps Corda' AND padrao = true);

INSERT INTO exercicios (id, nome, musculo_alvo, musculo_secundario, equipamento, observacoes, padrao, criado_em)
SELECT gen_random_uuid(), 'Supino Pegada Fechada', 'Tríceps', 'Peitoral', 'Barra', 'Mãos próximas', true, CURRENT_TIMESTAMP
WHERE NOT EXISTS (SELECT 1 FROM exercicios WHERE nome = 'Supino Pegada Fechada' AND padrao = true);

-- Abdômen (9 exercícios)
INSERT INTO exercicios (id, nome, musculo_alvo, musculo_secundario, equipamento, observacoes, padrao, criado_em)
SELECT gen_random_uuid(), 'Abdominal Supra', 'Reto Abdominal', NULL, 'Peso Corporal', 'Elevar tronco', true, CURRENT_TIMESTAMP
WHERE NOT EXISTS (SELECT 1 FROM exercicios WHERE nome = 'Abdominal Supra' AND padrao = true);

INSERT INTO exercicios (id, nome, musculo_alvo, musculo_secundario, equipamento, observacoes, padrao, criado_em)
SELECT gen_random_uuid(), 'Abdominal Infra', 'Reto Abdominal Inferior', NULL, 'Peso Corporal', 'Elevar pernas', true, CURRENT_TIMESTAMP
WHERE NOT EXISTS (SELECT 1 FROM exercicios WHERE nome = 'Abdominal Infra' AND padrao = true);

INSERT INTO exercicios (id, nome, musculo_alvo, musculo_secundario, equipamento, observacoes, padrao, criado_em)
SELECT gen_random_uuid(), 'Prancha Isométrica', 'Core', NULL, 'Peso Corporal', 'Manter posição estática', true, CURRENT_TIMESTAMP
WHERE NOT EXISTS (SELECT 1 FROM exercicios WHERE nome = 'Prancha Isométrica' AND padrao = true);

INSERT INTO exercicios (id, nome, musculo_alvo, musculo_secundario, equipamento, observacoes, padrao, criado_em)
SELECT gen_random_uuid(), 'Prancha Lateral', 'Oblíquo', 'Core', 'Peso Corporal', 'Lateral direita e esquerda', true, CURRENT_TIMESTAMP
WHERE NOT EXISTS (SELECT 1 FROM exercicios WHERE nome = 'Prancha Lateral' AND padrao = true);

INSERT INTO exercicios (id, nome, musculo_alvo, musculo_secundario, equipamento, observacoes, padrao, criado_em)
SELECT gen_random_uuid(), 'Abdominal Bicicleta', 'Reto Abdominal', 'Oblíquo', 'Peso Corporal', 'Cotovelo ao joelho oposto', true, CURRENT_TIMESTAMP
WHERE NOT EXISTS (SELECT 1 FROM exercicios WHERE nome = 'Abdominal Bicicleta' AND padrao = true);

INSERT INTO exercicios (id, nome, musculo_alvo, musculo_secundario, equipamento, observacoes, padrao, criado_em)
SELECT gen_random_uuid(), 'Elevação de Pernas', 'Reto Abdominal Inferior', NULL, 'Peso Corporal', 'Pernas estendidas', true, CURRENT_TIMESTAMP
WHERE NOT EXISTS (SELECT 1 FROM exercicios WHERE nome = 'Elevação de Pernas' AND padrao = true);

INSERT INTO exercicios (id, nome, musculo_alvo, musculo_secundario, equipamento, observacoes, padrao, criado_em)
SELECT gen_random_uuid(), 'Abdominal Canivete', 'Reto Abdominal', NULL, 'Peso Corporal', 'Elevar tronco e pernas juntos', true, CURRENT_TIMESTAMP
WHERE NOT EXISTS (SELECT 1 FROM exercicios WHERE nome = 'Abdominal Canivete' AND padrao = true);

INSERT INTO exercicios (id, nome, musculo_alvo, musculo_secundario, equipamento, observacoes, padrao, criado_em)
SELECT gen_random_uuid(), 'Russian Twist', 'Oblíquo', 'Core', 'Peso Corporal', 'Rotação do tronco', true, CURRENT_TIMESTAMP
WHERE NOT EXISTS (SELECT 1 FROM exercicios WHERE nome = 'Russian Twist' AND padrao = true);

INSERT INTO exercicios (id, nome, musculo_alvo, musculo_secundario, equipamento, observacoes, padrao, criado_em)
SELECT gen_random_uuid(), 'Abdominal na Polia', 'Reto Abdominal', NULL, 'Cabo', 'Ajoelhado, contrair abdômen', true, CURRENT_TIMESTAMP
WHERE NOT EXISTS (SELECT 1 FROM exercicios WHERE nome = 'Abdominal na Polia' AND padrao = true);

-- =========================================
-- FIM DOS 70 EXERCÍCIOS
-- =========================================

-- ==========================================
-- TREINOS PADRÃO (2 por objetivo = 8 treinos)
-- ==========================================

-- HIPERTROFIA - Treino 1: Push/Pull/Legs (Dia 1 - Push)
DO $$
DECLARE
    v_treino_id UUID;
    v_exercicio_id UUID;
BEGIN
    -- Criar treino se não existe
    IF NOT EXISTS (SELECT 1 FROM treinos WHERE nome = 'Hipertrofia - Push (Peito, Ombro, Tríceps)' AND padrao = true) THEN
        v_treino_id := gen_random_uuid();
        
        INSERT INTO treinos (id, nome, descricao, objetivo, padrao, usuario_id, criado_em, atualizado_em)
        VALUES (
            v_treino_id,
            'Hipertrofia - Push (Peito, Ombro, Tríceps)',
            'Treino de empurrão focado em volume e hipertrofia muscular',
            'HIPERTROFIA',
            true,
            NULL,
            CURRENT_TIMESTAMP,
            CURRENT_TIMESTAMP
        );
        
        -- Adicionar exercícios
        SELECT id INTO v_exercicio_id FROM exercicios WHERE nome = 'Supino Reto' AND padrao = true LIMIT 1;
        INSERT INTO exercicios_treino (id, treino_id, exercicio_id, ordem, series, repeticoes, carga_kg, descanso_segundos)
        VALUES (gen_random_uuid(), v_treino_id, v_exercicio_id, 1, 4, 10, NULL, 90);
        
        SELECT id INTO v_exercicio_id FROM exercicios WHERE nome = 'Supino Inclinado' AND padrao = true LIMIT 1;
        INSERT INTO exercicios_treino (id, treino_id, exercicio_id, ordem, series, repeticoes, carga_kg, descanso_segundos)
        VALUES (gen_random_uuid(), v_treino_id, v_exercicio_id, 2, 4, 10, NULL, 90);
        
        SELECT id INTO v_exercicio_id FROM exercicios WHERE nome = 'Crucifixo Reto' AND padrao = true LIMIT 1;
        INSERT INTO exercicios_treino (id, treino_id, exercicio_id, ordem, series, repeticoes, carga_kg, descanso_segundos)
        VALUES (gen_random_uuid(), v_treino_id, v_exercicio_id, 3, 3, 12, NULL, 60);
        
        SELECT id INTO v_exercicio_id FROM exercicios WHERE nome = 'Desenvolvimento com Halteres' AND padrao = true LIMIT 1;
        INSERT INTO exercicios_treino (id, treino_id, exercicio_id, ordem, series, repeticoes, carga_kg, descanso_segundos)
        VALUES (gen_random_uuid(), v_treino_id, v_exercicio_id, 4, 4, 10, NULL, 90);
        
        SELECT id INTO v_exercicio_id FROM exercicios WHERE nome = 'Elevação Lateral' AND padrao = true LIMIT 1;
        INSERT INTO exercicios_treino (id, treino_id, exercicio_id, ordem, series, repeticoes, carga_kg, descanso_segundos)
        VALUES (gen_random_uuid(), v_treino_id, v_exercicio_id, 5, 3, 12, NULL, 60);
        
        SELECT id INTO v_exercicio_id FROM exercicios WHERE nome = 'Tríceps Pulley' AND padrao = true LIMIT 1;
        INSERT INTO exercicios_treino (id, treino_id, exercicio_id, ordem, series, repeticoes, carga_kg, descanso_segundos)
        VALUES (gen_random_uuid(), v_treino_id, v_exercicio_id, 6, 3, 12, NULL, 60);
        
        SELECT id INTO v_exercicio_id FROM exercicios WHERE nome = 'Tríceps Testa' AND padrao = true LIMIT 1;
        INSERT INTO exercicios_treino (id, treino_id, exercicio_id, ordem, series, repeticoes, carga_kg, descanso_segundos)
        VALUES (gen_random_uuid(), v_treino_id, v_exercicio_id, 7, 3, 10, NULL, 60);
    END IF;
END $$;

-- HIPERTROFIA - Treino 2: Pull (Costas e Bíceps)
DO $$
DECLARE
    v_treino_id UUID;
    v_exercicio_id UUID;
BEGIN
    IF NOT EXISTS (SELECT 1 FROM treinos WHERE nome = 'Hipertrofia - Pull (Costas e Bíceps)' AND padrao = true) THEN
        v_treino_id := gen_random_uuid();
        
        INSERT INTO treinos (id, nome, descricao, objetivo, padrao, usuario_id, criado_em, atualizado_em)
        VALUES (
            v_treino_id,
            'Hipertrofia - Pull (Costas e Bíceps)',
            'Treino de puxada focado em volume e desenvolvimento muscular',
            'HIPERTROFIA',
            true,
            NULL,
            CURRENT_TIMESTAMP,
            CURRENT_TIMESTAMP
        );
        
        SELECT id INTO v_exercicio_id FROM exercicios WHERE nome = 'Barra Fixa' AND padrao = true LIMIT 1;
        INSERT INTO exercicios_treino (id, treino_id, exercicio_id, ordem, series, repeticoes, carga_kg, descanso_segundos)
        VALUES (gen_random_uuid(), v_treino_id, v_exercicio_id, 1, 4, 10, NULL, 90);
        
        SELECT id INTO v_exercicio_id FROM exercicios WHERE nome = 'Remada Curvada' AND padrao = true LIMIT 1;
        INSERT INTO exercicios_treino (id, treino_id, exercicio_id, ordem, series, repeticoes, carga_kg, descanso_segundos)
        VALUES (gen_random_uuid(), v_treino_id, v_exercicio_id, 2, 4, 10, NULL, 90);
        
        SELECT id INTO v_exercicio_id FROM exercicios WHERE nome = 'Remada Baixa' AND padrao = true LIMIT 1;
        INSERT INTO exercicios_treino (id, treino_id, exercicio_id, ordem, series, repeticoes, carga_kg, descanso_segundos)
        VALUES (gen_random_uuid(), v_treino_id, v_exercicio_id, 3, 3, 12, NULL, 60);
        
        SELECT id INTO v_exercicio_id FROM exercicios WHERE nome = 'Pulldown Pegada Aberta' AND padrao = true LIMIT 1;
        INSERT INTO exercicios_treino (id, treino_id, exercicio_id, ordem, series, repeticoes, carga_kg, descanso_segundos)
        VALUES (gen_random_uuid(), v_treino_id, v_exercicio_id, 4, 3, 12, NULL, 60);
        
        SELECT id INTO v_exercicio_id FROM exercicios WHERE nome = 'Rosca Direta com Barra' AND padrao = true LIMIT 1;
        INSERT INTO exercicios_treino (id, treino_id, exercicio_id, ordem, series, repeticoes, carga_kg, descanso_segundos)
        VALUES (gen_random_uuid(), v_treino_id, v_exercicio_id, 5, 3, 10, NULL, 60);
        
        SELECT id INTO v_exercicio_id FROM exercicios WHERE nome = 'Rosca Martelo' AND padrao = true LIMIT 1;
        INSERT INTO exercicios_treino (id, treino_id, exercicio_id, ordem, series, repeticoes, carga_kg, descanso_segundos)
        VALUES (gen_random_uuid(), v_treino_id, v_exercicio_id, 6, 3, 12, NULL, 60);
    END IF;
END $$;

-- EMAGRECIMENTO - Treino 1: Full Body Alta Intensidade
DO $$
DECLARE
    v_treino_id UUID;
    v_exercicio_id UUID;
BEGIN
    IF NOT EXISTS (SELECT 1 FROM treinos WHERE nome = 'Emagrecimento - Full Body Circuito' AND padrao = true) THEN
        v_treino_id := gen_random_uuid();
        
        INSERT INTO treinos (id, nome, descricao, objetivo, padrao, usuario_id, criado_em, atualizado_em)
        VALUES (
            v_treino_id,
            'Emagrecimento - Full Body Circuito',
            'Treino de corpo inteiro em circuito para queima calórica',
            'EMAGRECIMENTO',
            true,
            NULL,
            CURRENT_TIMESTAMP,
            CURRENT_TIMESTAMP
        );
        
        SELECT id INTO v_exercicio_id FROM exercicios WHERE nome = 'Agachamento Livre' AND padrao = true LIMIT 1;
        INSERT INTO exercicios_treino (id, treino_id, exercicio_id, ordem, series, repeticoes, carga_kg, descanso_segundos)
        VALUES (gen_random_uuid(), v_treino_id, v_exercicio_id, 1, 3, 15, NULL, 30);
        
        SELECT id INTO v_exercicio_id FROM exercicios WHERE nome = 'Flexão de Braço' AND padrao = true LIMIT 1;
        INSERT INTO exercicios_treino (id, treino_id, exercicio_id, ordem, series, repeticoes, carga_kg, descanso_segundos)
        VALUES (gen_random_uuid(), v_treino_id, v_exercicio_id, 2, 3, 15, NULL, 30);
        
        SELECT id INTO v_exercicio_id FROM exercicios WHERE nome = 'Remada Curvada' AND padrao = true LIMIT 1;
        INSERT INTO exercicios_treino (id, treino_id, exercicio_id, ordem, series, repeticoes, carga_kg, descanso_segundos)
        VALUES (gen_random_uuid(), v_treino_id, v_exercicio_id, 3, 3, 15, NULL, 30);
        
        SELECT id INTO v_exercicio_id FROM exercicios WHERE nome = 'Afundo' AND padrao = true LIMIT 1;
        INSERT INTO exercicios_treino (id, treino_id, exercicio_id, ordem, series, repeticoes, carga_kg, descanso_segundos)
        VALUES (gen_random_uuid(), v_treino_id, v_exercicio_id, 4, 3, 20, NULL, 30);
        
        SELECT id INTO v_exercicio_id FROM exercicios WHERE nome = 'Desenvolvimento com Halteres' AND padrao = true LIMIT 1;
        INSERT INTO exercicios_treino (id, treino_id, exercicio_id, ordem, series, repeticoes, carga_kg, descanso_segundos)
        VALUES (gen_random_uuid(), v_treino_id, v_exercicio_id, 5, 3, 15, NULL, 30);
        
        SELECT id INTO v_exercicio_id FROM exercicios WHERE nome = 'Prancha Isométrica' AND padrao = true LIMIT 1;
        INSERT INTO exercicios_treino (id, treino_id, exercicio_id, ordem, series, repeticoes, carga_kg, descanso_segundos, observacoes)
        VALUES (gen_random_uuid(), v_treino_id, v_exercicio_id, 6, 3, 1, NULL, 30, 'Manter por 60 segundos');
    END IF;
END $$;

-- EMAGRECIMENTO - Treino 2: HIIT Metabólico
DO $$
DECLARE
    v_treino_id UUID;
    v_exercicio_id UUID;
BEGIN
    IF NOT EXISTS (SELECT 1 FROM treinos WHERE nome = 'Emagrecimento - HIIT Metabólico' AND padrao = true) THEN
        v_treino_id := gen_random_uuid();
        
        INSERT INTO treinos (id, nome, descricao, objetivo, padrao, usuario_id, criado_em, atualizado_em)
        VALUES (
            v_treino_id,
            'Emagrecimento - HIIT Metabólico',
            'Treino intervalado de alta intensidade focado em perda de gordura',
            'EMAGRECIMENTO',
            true,
            NULL,
            CURRENT_TIMESTAMP,
            CURRENT_TIMESTAMP
        );
        
        SELECT id INTO v_exercicio_id FROM exercicios WHERE nome = 'Leg Press 45' AND padrao = true LIMIT 1;
        INSERT INTO exercicios_treino (id, treino_id, exercicio_id, ordem, series, repeticoes, carga_kg, descanso_segundos)
        VALUES (gen_random_uuid(), v_treino_id, v_exercicio_id, 1, 4, 20, NULL, 45);
        
        SELECT id INTO v_exercicio_id FROM exercicios WHERE nome = 'Supino Reto' AND padrao = true LIMIT 1;
        INSERT INTO exercicios_treino (id, treino_id, exercicio_id, ordem, series, repeticoes, carga_kg, descanso_segundos)
        VALUES (gen_random_uuid(), v_treino_id, v_exercicio_id, 2, 4, 15, NULL, 45);
        
        SELECT id INTO v_exercicio_id FROM exercicios WHERE nome = 'Puxada Frontal' AND padrao = true LIMIT 1;
        INSERT INTO exercicios_treino (id, treino_id, exercicio_id, ordem, series, repeticoes, carga_kg, descanso_segundos)
        VALUES (gen_random_uuid(), v_treino_id, v_exercicio_id, 3, 4, 15, NULL, 45);
        
        SELECT id INTO v_exercicio_id FROM exercicios WHERE nome = 'Stiff' AND padrao = true LIMIT 1;
        INSERT INTO exercicios_treino (id, treino_id, exercicio_id, ordem, series, repeticoes, carga_kg, descanso_segundos)
        VALUES (gen_random_uuid(), v_treino_id, v_exercicio_id, 4, 3, 15, NULL, 45);
        
        SELECT id INTO v_exercicio_id FROM exercicios WHERE nome = 'Abdominal Bicicleta' AND padrao = true LIMIT 1;
        INSERT INTO exercicios_treino (id, treino_id, exercicio_id, ordem, series, repeticoes, carga_kg, descanso_segundos)
        VALUES (gen_random_uuid(), v_treino_id, v_exercicio_id, 5, 4, 25, NULL, 30);
    END IF;
END $$;

-- PERFORMANCE - Treino 1: Força e Potência
DO $$
DECLARE
    v_treino_id UUID;
    v_exercicio_id UUID;
BEGIN
    IF NOT EXISTS (SELECT 1 FROM treinos WHERE nome = 'Performance - Força e Potência' AND padrao = true) THEN
        v_treino_id := gen_random_uuid();
        
        INSERT INTO treinos (id, nome, descricao, objetivo, padrao, usuario_id, criado_em, atualizado_em)
        VALUES (
            v_treino_id,
            'Performance - Força e Potência',
            'Treino focado em desenvolvimento de força máxima e explosão',
            'PERFORMANCE',
            true,
            NULL,
            CURRENT_TIMESTAMP,
            CURRENT_TIMESTAMP
        );
        
        SELECT id INTO v_exercicio_id FROM exercicios WHERE nome = 'Agachamento Livre' AND padrao = true LIMIT 1;
        INSERT INTO exercicios_treino (id, treino_id, exercicio_id, ordem, series, repeticoes, carga_kg, descanso_segundos)
        VALUES (gen_random_uuid(), v_treino_id, v_exercicio_id, 1, 5, 5, NULL, 180);
        
        SELECT id INTO v_exercicio_id FROM exercicios WHERE nome = 'Levantamento Terra' AND padrao = true LIMIT 1;
        INSERT INTO exercicios_treino (id, treino_id, exercicio_id, ordem, series, repeticoes, carga_kg, descanso_segundos)
        VALUES (gen_random_uuid(), v_treino_id, v_exercicio_id, 2, 5, 5, NULL, 180);
        
        SELECT id INTO v_exercicio_id FROM exercicios WHERE nome = 'Supino Reto' AND padrao = true LIMIT 1;
        INSERT INTO exercicios_treino (id, treino_id, exercicio_id, ordem, series, repeticoes, carga_kg, descanso_segundos)
        VALUES (gen_random_uuid(), v_treino_id, v_exercicio_id, 3, 5, 5, NULL, 180);
        
        SELECT id INTO v_exercicio_id FROM exercicios WHERE nome = 'Barra Fixa' AND padrao = true LIMIT 1;
        INSERT INTO exercicios_treino (id, treino_id, exercicio_id, ordem, series, repeticoes, carga_kg, descanso_segundos, observacoes)
        VALUES (gen_random_uuid(), v_treino_id, v_exercicio_id, 4, 4, 8, NULL, 120, 'Adicionar peso se necessário');
        
        SELECT id INTO v_exercicio_id FROM exercicios WHERE nome = 'Desenvolvimento Militar' AND padrao = true LIMIT 1;
        INSERT INTO exercicios_treino (id, treino_id, exercicio_id, ordem, series, repeticoes, carga_kg, descanso_segundos)
        VALUES (gen_random_uuid(), v_treino_id, v_exercicio_id, 5, 4, 6, NULL, 120);
    END IF;
END $$;

-- PERFORMANCE - Treino 2: Resistência Muscular
DO $$
DECLARE
    v_treino_id UUID;
    v_exercicio_id UUID;
BEGIN
    IF NOT EXISTS (SELECT 1 FROM treinos WHERE nome = 'Performance - Resistência Muscular' AND padrao = true) THEN
        v_treino_id := gen_random_uuid();
        
        INSERT INTO treinos (id, nome, descricao, objetivo, padrao, usuario_id, criado_em, atualizado_em)
        VALUES (
            v_treino_id,
            'Performance - Resistência Muscular',
            'Treino focado em resistência e capacidade de trabalho',
            'PERFORMANCE',
            true,
            NULL,
            CURRENT_TIMESTAMP,
            CURRENT_TIMESTAMP
        );
        
        SELECT id INTO v_exercicio_id FROM exercicios WHERE nome = 'Leg Press 45' AND padrao = true LIMIT 1;
        INSERT INTO exercicios_treino (id, treino_id, exercicio_id, ordem, series, repeticoes, carga_kg, descanso_segundos)
        VALUES (gen_random_uuid(), v_treino_id, v_exercicio_id, 1, 4, 20, NULL, 60);
        
        SELECT id INTO v_exercicio_id FROM exercicios WHERE nome = 'Afundo Búlgaro' AND padrao = true LIMIT 1;
        INSERT INTO exercicios_treino (id, treino_id, exercicio_id, ordem, series, repeticoes, carga_kg, descanso_segundos)
        VALUES (gen_random_uuid(), v_treino_id, v_exercicio_id, 2, 3, 15, NULL, 60);
        
        SELECT id INTO v_exercicio_id FROM exercicios WHERE nome = 'Remada Curvada' AND padrao = true LIMIT 1;
        INSERT INTO exercicios_treino (id, treino_id, exercicio_id, ordem, series, repeticoes, carga_kg, descanso_segundos)
        VALUES (gen_random_uuid(), v_treino_id, v_exercicio_id, 3, 4, 15, NULL, 60);
        
        SELECT id INTO v_exercicio_id FROM exercicios WHERE nome = 'Supino com Halteres' AND padrao = true LIMIT 1;
        INSERT INTO exercicios_treino (id, treino_id, exercicio_id, ordem, series, repeticoes, carga_kg, descanso_segundos)
        VALUES (gen_random_uuid(), v_treino_id, v_exercicio_id, 4, 4, 15, NULL, 60);
        
        SELECT id INTO v_exercicio_id FROM exercicios WHERE nome = 'Prancha Isométrica' AND padrao = true LIMIT 1;
        INSERT INTO exercicios_treino (id, treino_id, exercicio_id, ordem, series, repeticoes, carga_kg, descanso_segundos, observacoes)
        VALUES (gen_random_uuid(), v_treino_id, v_exercicio_id, 5, 3, 1, NULL, 45, 'Manter por 90 segundos');
    END IF;
END $$;

-- SAUDE - Treino 1: Iniciante Equilibrado
DO $$
DECLARE
    v_treino_id UUID;
    v_exercicio_id UUID;
BEGIN
    IF NOT EXISTS (SELECT 1 FROM treinos WHERE nome = 'Saúde - Iniciante Equilibrado' AND padrao = true) THEN
        v_treino_id := gen_random_uuid();
        
        INSERT INTO treinos (id, nome, descricao, objetivo, padrao, usuario_id, criado_em, atualizado_em)
        VALUES (
            v_treino_id,
            'Saúde - Iniciante Equilibrado',
            'Treino básico e seguro para iniciantes focado em saúde geral',
            'SAUDE',
            true,
            NULL,
            CURRENT_TIMESTAMP,
            CURRENT_TIMESTAMP
        );
        
        SELECT id INTO v_exercicio_id FROM exercicios WHERE nome = 'Leg Press 45' AND padrao = true LIMIT 1;
        INSERT INTO exercicios_treino (id, treino_id, exercicio_id, ordem, series, repeticoes, carga_kg, descanso_segundos)
        VALUES (gen_random_uuid(), v_treino_id, v_exercicio_id, 1, 3, 12, NULL, 60);
        
        SELECT id INTO v_exercicio_id FROM exercicios WHERE nome = 'Cadeira Extensora' AND padrao = true LIMIT 1;
        INSERT INTO exercicios_treino (id, treino_id, exercicio_id, ordem, series, repeticoes, carga_kg, descanso_segundos)
        VALUES (gen_random_uuid(), v_treino_id, v_exercicio_id, 2, 3, 12, NULL, 60);
        
        SELECT id INTO v_exercicio_id FROM exercicios WHERE nome = 'Puxada Frontal' AND padrao = true LIMIT 1;
        INSERT INTO exercicios_treino (id, treino_id, exercicio_id, ordem, series, repeticoes, carga_kg, descanso_segundos)
        VALUES (gen_random_uuid(), v_treino_id, v_exercicio_id, 3, 3, 12, NULL, 60);
        
        SELECT id INTO v_exercicio_id FROM exercicios WHERE nome = 'Supino com Halteres' AND padrao = true LIMIT 1;
        INSERT INTO exercicios_treino (id, treino_id, exercicio_id, ordem, series, repeticoes, carga_kg, descanso_segundos)
        VALUES (gen_random_uuid(), v_treino_id, v_exercicio_id, 4, 3, 12, NULL, 60);
        
        SELECT id INTO v_exercicio_id FROM exercicios WHERE nome = 'Elevação Lateral' AND padrao = true LIMIT 1;
        INSERT INTO exercicios_treino (id, treino_id, exercicio_id, ordem, series, repeticoes, carga_kg, descanso_segundos)
        VALUES (gen_random_uuid(), v_treino_id, v_exercicio_id, 5, 2, 12, NULL, 60);
        
        SELECT id INTO v_exercicio_id FROM exercicios WHERE nome = 'Abdominal Supra' AND padrao = true LIMIT 1;
        INSERT INTO exercicios_treino (id, treino_id, exercicio_id, ordem, series, repeticoes, carga_kg, descanso_segundos)
        VALUES (gen_random_uuid(), v_treino_id, v_exercicio_id, 6, 3, 15, NULL, 45);
    END IF;
END $$;

-- SAUDE - Treino 2: Mobilidade e Funcional
DO $$
DECLARE
    v_treino_id UUID;
    v_exercicio_id UUID;
BEGIN
    IF NOT EXISTS (SELECT 1 FROM treinos WHERE nome = 'Saúde - Mobilidade e Funcional' AND padrao = true) THEN
        v_treino_id := gen_random_uuid();
        
        INSERT INTO treinos (id, nome, descricao, objetivo, padrao, usuario_id, criado_em, atualizado_em)
        VALUES (
            v_treino_id,
            'Saúde - Mobilidade e Funcional',
            'Treino funcional focado em movimentos cotidianos e mobilidade',
            'SAUDE',
            true,
            NULL,
            CURRENT_TIMESTAMP,
            CURRENT_TIMESTAMP
        );
        
        SELECT id INTO v_exercicio_id FROM exercicios WHERE nome = 'Agachamento Livre' AND padrao = true LIMIT 1;
        INSERT INTO exercicios_treino (id, treino_id, exercicio_id, ordem, series, repeticoes, carga_kg, descanso_segundos, observacoes)
        VALUES (gen_random_uuid(), v_treino_id, v_exercicio_id, 1, 3, 12, NULL, 60, 'Peso leve, foco na técnica');
        
        SELECT id INTO v_exercicio_id FROM exercicios WHERE nome = 'Afundo' AND padrao = true LIMIT 1;
        INSERT INTO exercicios_treino (id, treino_id, exercicio_id, ordem, series, repeticoes, carga_kg, descanso_segundos)
        VALUES (gen_random_uuid(), v_treino_id, v_exercicio_id, 2, 3, 12, NULL, 60);
        
        SELECT id INTO v_exercicio_id FROM exercicios WHERE nome = 'Flexão de Braço' AND padrao = true LIMIT 1;
        INSERT INTO exercicios_treino (id, treino_id, exercicio_id, ordem, series, repeticoes, carga_kg, descanso_segundos, observacoes)
        VALUES (gen_random_uuid(), v_treino_id, v_exercicio_id, 3, 3, 10, NULL, 60, 'Pode ser com joelhos apoiados');
        
        SELECT id INTO v_exercicio_id FROM exercicios WHERE nome = 'Remada Unilateral' AND padrao = true LIMIT 1;
        INSERT INTO exercicios_treino (id, treino_id, exercicio_id, ordem, series, repeticoes, carga_kg, descanso_segundos)
        VALUES (gen_random_uuid(), v_treino_id, v_exercicio_id, 4, 3, 12, NULL, 60);
        
        SELECT id INTO v_exercicio_id FROM exercicios WHERE nome = 'Prancha Isométrica' AND padrao = true LIMIT 1;
        INSERT INTO exercicios_treino (id, treino_id, exercicio_id, ordem, series, repeticoes, carga_kg, descanso_segundos, observacoes)
        VALUES (gen_random_uuid(), v_treino_id, v_exercicio_id, 5, 3, 1, NULL, 60, 'Manter por 30-45 segundos');
        
        SELECT id INTO v_exercicio_id FROM exercicios WHERE nome = 'Prancha Lateral' AND padrao = true LIMIT 1;
        INSERT INTO exercicios_treino (id, treino_id, exercicio_id, ordem, series, repeticoes, carga_kg, descanso_segundos, observacoes)
        VALUES (gen_random_uuid(), v_treino_id, v_exercicio_id, 6, 2, 1, NULL, 45, 'Cada lado por 30 segundos');
    END IF;
END $$;

-- =========================================
-- FIM DOS TREINOS PADRÃO
-- =========================================

COMMIT;
