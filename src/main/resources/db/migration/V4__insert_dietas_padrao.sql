-- V4: Criar 2 dietas padrão para cada objetivo (HIPERTROFIA, EMAGRECIMENTO, PERFORMANCE, SAUDE)
-- Autor: Sistema V-Shape
-- Data: 2025-12-23
-- Descrição: 8 dietas padrão com refeições vinculadas

DO $$
DECLARE
    v_dieta_id UUID;
    v_refeicao_id UUID;
BEGIN
    -- ========== DIETA 1: HIPERTROFIA - GANHO DE MASSA (3500 kcal) ==========
    IF NOT EXISTS (SELECT 1 FROM dietas WHERE nome = 'Hipertrofia - Ganho de Massa' AND padrao = true) THEN
        v_dieta_id := gen_random_uuid();
        INSERT INTO dietas (id, nome, descricao, objetivo, padrao, criada_em)
        VALUES (v_dieta_id, 'Hipertrofia - Ganho de Massa', 
                'Dieta hipercalórica para ganho de massa muscular com alto teor proteico', 
                'HIPERTROFIA', true, NOW());

        -- Vincular Café da Manhã - Hipertrofia
        SELECT id INTO v_refeicao_id FROM refeicoes WHERE nome = 'Café da Manhã - Hipertrofia' AND padrao = true LIMIT 1;
        IF v_refeicao_id IS NOT NULL THEN
            INSERT INTO refeicoes_dieta (id, dieta_id, refeicao_id, ordem) 
            VALUES (gen_random_uuid(), v_dieta_id, v_refeicao_id, 1);
        END IF;

        -- Vincular Almoço - Hipertrofia
        SELECT id INTO v_refeicao_id FROM refeicoes WHERE nome = 'Almoço - Hipertrofia' AND padrao = true LIMIT 1;
        IF v_refeicao_id IS NOT NULL THEN
            INSERT INTO refeicoes_dieta (id, dieta_id, refeicao_id, ordem) 
            VALUES (gen_random_uuid(), v_dieta_id, v_refeicao_id, 2);
        END IF;

        -- Vincular Lanche da Tarde - Pré-Treino
        SELECT id INTO v_refeicao_id FROM refeicoes WHERE nome = 'Lanche da Tarde - Pré-Treino' AND padrao = true LIMIT 1;
        IF v_refeicao_id IS NOT NULL THEN
            INSERT INTO refeicoes_dieta (id, dieta_id, refeicao_id, ordem) 
            VALUES (gen_random_uuid(), v_dieta_id, v_refeicao_id, 3);
        END IF;

        -- Vincular Ceia - Manutenção Muscular
        SELECT id INTO v_refeicao_id FROM refeicoes WHERE nome = 'Ceia - Manutenção Muscular' AND padrao = true LIMIT 1;
        IF v_refeicao_id IS NOT NULL THEN
            INSERT INTO refeicoes_dieta (id, dieta_id, refeicao_id, ordem) 
            VALUES (gen_random_uuid(), v_dieta_id, v_refeicao_id, 4);
        END IF;
    END IF;

    -- ========== DIETA 2: HIPERTROFIA - BULKING LIMPO (3200 kcal) ==========
    IF NOT EXISTS (SELECT 1 FROM dietas WHERE nome = 'Hipertrofia - Bulking Limpo' AND padrao = true) THEN
        v_dieta_id := gen_random_uuid();
        INSERT INTO dietas (id, nome, descricao, objetivo, padrao, criada_em)
        VALUES (v_dieta_id, 'Hipertrofia - Bulking Limpo', 
                'Ganho de massa muscular com controle de gordura corporal', 
                'HIPERTROFIA', true, NOW());

        -- Vincular as mesmas refeições básicas
        SELECT id INTO v_refeicao_id FROM refeicoes WHERE nome = 'Café da Manhã - Hipertrofia' AND padrao = true LIMIT 1;
        IF v_refeicao_id IS NOT NULL THEN
            INSERT INTO refeicoes_dieta (id, dieta_id, refeicao_id, ordem) 
            VALUES (gen_random_uuid(), v_dieta_id, v_refeicao_id, 1);
        END IF;

        SELECT id INTO v_refeicao_id FROM refeicoes WHERE nome = 'Almoço - Hipertrofia' AND padrao = true LIMIT 1;
        IF v_refeicao_id IS NOT NULL THEN
            INSERT INTO refeicoes_dieta (id, dieta_id, refeicao_id, ordem) 
            VALUES (gen_random_uuid(), v_dieta_id, v_refeicao_id, 2);
        END IF;

        SELECT id INTO v_refeicao_id FROM refeicoes WHERE nome = 'Jantar - Emagrecimento' AND padrao = true LIMIT 1;
        IF v_refeicao_id IS NOT NULL THEN
            INSERT INTO refeicoes_dieta (id, dieta_id, refeicao_id, ordem) 
            VALUES (gen_random_uuid(), v_dieta_id, v_refeicao_id, 3);
        END IF;
    END IF;

    -- ========== DIETA 3: EMAGRECIMENTO - DÉFICIT CALÓRICO (1800 kcal) ==========
    IF NOT EXISTS (SELECT 1 FROM dietas WHERE nome = 'Emagrecimento - Déficit Calórico' AND padrao = true) THEN
        v_dieta_id := gen_random_uuid();
        INSERT INTO dietas (id, nome, descricao, objetivo, padrao, criada_em)
        VALUES (v_dieta_id, 'Emagrecimento - Déficit Calórico', 
                'Dieta hipocalórica para perda de gordura com preservação muscular', 
                'EMAGRECIMENTO', true, NOW());

        SELECT id INTO v_refeicao_id FROM refeicoes WHERE nome = 'Jantar - Emagrecimento' AND padrao = true LIMIT 1;
        IF v_refeicao_id IS NOT NULL THEN
            INSERT INTO refeicoes_dieta (id, dieta_id, refeicao_id, ordem) 
            VALUES (gen_random_uuid(), v_dieta_id, v_refeicao_id, 1);
            INSERT INTO refeicoes_dieta (id, dieta_id, refeicao_id, ordem) 
            VALUES (gen_random_uuid(), v_dieta_id, v_refeicao_id, 2);
            INSERT INTO refeicoes_dieta (id, dieta_id, refeicao_id, ordem) 
            VALUES (gen_random_uuid(), v_dieta_id, v_refeicao_id, 3);
        END IF;
    END IF;

    -- ========== DIETA 4: EMAGRECIMENTO - LOW CARB (1600 kcal) ==========
    IF NOT EXISTS (SELECT 1 FROM dietas WHERE nome = 'Emagrecimento - Low Carb' AND padrao = true) THEN
        v_dieta_id := gen_random_uuid();
        INSERT INTO dietas (id, nome, descricao, objetivo, padrao, criada_em)
        VALUES (v_dieta_id, 'Emagrecimento - Low Carb', 
                'Dieta com redução de carboidratos para acelerar perda de gordura', 
                'EMAGRECIMENTO', true, NOW());

        SELECT id INTO v_refeicao_id FROM refeicoes WHERE nome = 'Jantar - Emagrecimento' AND padrao = true LIMIT 1;
        IF v_refeicao_id IS NOT NULL THEN
            INSERT INTO refeicoes_dieta (id, dieta_id, refeicao_id, ordem) 
            VALUES (gen_random_uuid(), v_dieta_id, v_refeicao_id, 1);
            INSERT INTO refeicoes_dieta (id, dieta_id, refeicao_id, ordem) 
            VALUES (gen_random_uuid(), v_dieta_id, v_refeicao_id, 2);
        END IF;

        SELECT id INTO v_refeicao_id FROM refeicoes WHERE nome = 'Ceia - Manutenção Muscular' AND padrao = true LIMIT 1;
        IF v_refeicao_id IS NOT NULL THEN
            INSERT INTO refeicoes_dieta (id, dieta_id, refeicao_id, ordem) 
            VALUES (gen_random_uuid(), v_dieta_id, v_refeicao_id, 3);
        END IF;
    END IF;

    -- ========== DIETA 5: PERFORMANCE - ATLETA (3000 kcal) ==========
    IF NOT EXISTS (SELECT 1 FROM dietas WHERE nome = 'Performance - Atleta' AND padrao = true) THEN
        v_dieta_id := gen_random_uuid();
        INSERT INTO dietas (id, nome, descricao, objetivo, padrao, criada_em)
        VALUES (v_dieta_id, 'Performance - Atleta', 
                'Dieta para otimizar performance atlética com carboidratos balanceados', 
                'PERFORMANCE', true, NOW());

        SELECT id INTO v_refeicao_id FROM refeicoes WHERE nome = 'Café da Manhã - Hipertrofia' AND padrao = true LIMIT 1;
        IF v_refeicao_id IS NOT NULL THEN
            INSERT INTO refeicoes_dieta (id, dieta_id, refeicao_id, ordem) 
            VALUES (gen_random_uuid(), v_dieta_id, v_refeicao_id, 1);
        END IF;

        SELECT id INTO v_refeicao_id FROM refeicoes WHERE nome = 'Almoço - Hipertrofia' AND padrao = true LIMIT 1;
        IF v_refeicao_id IS NOT NULL THEN
            INSERT INTO refeicoes_dieta (id, dieta_id, refeicao_id, ordem) 
            VALUES (gen_random_uuid(), v_dieta_id, v_refeicao_id, 2);
        END IF;

        SELECT id INTO v_refeicao_id FROM refeicoes WHERE nome = 'Lanche da Tarde - Pré-Treino' AND padrao = true LIMIT 1;
        IF v_refeicao_id IS NOT NULL THEN
            INSERT INTO refeicoes_dieta (id, dieta_id, refeicao_id, ordem) 
            VALUES (gen_random_uuid(), v_dieta_id, v_refeicao_id, 3);
        END IF;
    END IF;

    -- ========== DIETA 6: PERFORMANCE - Resistência (2800 kcal) ==========
    IF NOT EXISTS (SELECT 1 FROM dietas WHERE nome = 'Performance - Resistência' AND padrao = true) THEN
        v_dieta_id := gen_random_uuid();
        INSERT INTO dietas (id, nome, descricao, objetivo, padrao, criada_em)
        VALUES (v_dieta_id, 'Performance - Resistência', 
                'Dieta focada em resistência e energia sustentada', 
                'PERFORMANCE', true, NOW());

        SELECT id INTO v_refeicao_id FROM refeicoes WHERE nome = 'Café da Manhã - Hipertrofia' AND padrao = true LIMIT 1;
        IF v_refeicao_id IS NOT NULL THEN
            INSERT INTO refeicoes_dieta (id, dieta_id, refeicao_id, ordem) 
            VALUES (gen_random_uuid(), v_dieta_id, v_refeicao_id, 1);
        END IF;

        SELECT id INTO v_refeicao_id FROM refeicoes WHERE nome = 'Almoço - Hipertrofia' AND padrao = true LIMIT 1;
        IF v_refeicao_id IS NOT NULL THEN
            INSERT INTO refeicoes_dieta (id, dieta_id, refeicao_id, ordem) 
            VALUES (gen_random_uuid(), v_dieta_id, v_refeicao_id, 2);
        END IF;

        SELECT id INTO v_refeicao_id FROM refeicoes WHERE nome = 'Jantar - Emagrecimento' AND padrao = true LIMIT 1;
        IF v_refeicao_id IS NOT NULL THEN
            INSERT INTO refeicoes_dieta (id, dieta_id, refeicao_id, ordem) 
            VALUES (gen_random_uuid(), v_dieta_id, v_refeicao_id, 3);
        END IF;
    END IF;

    -- ========== DIETA 7: SAÚDE - Equilibrada (2200 kcal) ==========
    IF NOT EXISTS (SELECT 1 FROM dietas WHERE nome = 'Saúde - Equilibrada' AND padrao = true) THEN
        v_dieta_id := gen_random_uuid();
        INSERT INTO dietas (id, nome, descricao, objetivo, padrao, criada_em)
        VALUES (v_dieta_id, 'Saúde - Equilibrada', 
                'Dieta balanceada para manutenção da saúde e bem-estar', 
                'SAUDE', true, NOW());

        SELECT id INTO v_refeicao_id FROM refeicoes WHERE nome = 'Café da Manhã - Hipertrofia' AND padrao = true LIMIT 1;
        IF v_refeicao_id IS NOT NULL THEN
            INSERT INTO refeicoes_dieta (id, dieta_id, refeicao_id, ordem) 
            VALUES (gen_random_uuid(), v_dieta_id, v_refeicao_id, 1);
        END IF;

        SELECT id INTO v_refeicao_id FROM refeicoes WHERE nome = 'Almoço - Hipertrofia' AND padrao = true LIMIT 1;
        IF v_refeicao_id IS NOT NULL THEN
            INSERT INTO refeicoes_dieta (id, dieta_id, refeicao_id, ordem) 
            VALUES (gen_random_uuid(), v_dieta_id, v_refeicao_id, 2);
        END IF;

        SELECT id INTO v_refeicao_id FROM refeicoes WHERE nome = 'Jantar - Emagrecimento' AND padrao = true LIMIT 1;
        IF v_refeicao_id IS NOT NULL THEN
            INSERT INTO refeicoes_dieta (id, dieta_id, refeicao_id, ordem) 
            VALUES (gen_random_uuid(), v_dieta_id, v_refeicao_id, 3);
        END IF;
    END IF;

    -- ========== DIETA 8: SAÚDE - Vegetariana (2000 kcal) ==========
    IF NOT EXISTS (SELECT 1 FROM dietas WHERE nome = 'Saúde - Vegetariana' AND padrao = true) THEN
        v_dieta_id := gen_random_uuid();
        INSERT INTO dietas (id, nome, descricao, objetivo, padrao, criada_em)
        VALUES (v_dieta_id, 'Saúde - Vegetariana', 
                'Dieta vegetariana balanceada com foco em saúde', 
                'SAUDE', true, NOW());

        SELECT id INTO v_refeicao_id FROM refeicoes WHERE nome = 'Café da Manhã - Hipertrofia' AND padrao = true LIMIT 1;
        IF v_refeicao_id IS NOT NULL THEN
            INSERT INTO refeicoes_dieta (id, dieta_id, refeicao_id, ordem) 
            VALUES (gen_random_uuid(), v_dieta_id, v_refeicao_id, 1);
        END IF;

        SELECT id INTO v_refeicao_id FROM refeicoes WHERE nome = 'Jantar - Emagrecimento' AND padrao = true LIMIT 1;
        IF v_refeicao_id IS NOT NULL THEN
            INSERT INTO refeicoes_dieta (id, dieta_id, refeicao_id, ordem) 
            VALUES (gen_random_uuid(), v_dieta_id, v_refeicao_id, 2);
        END IF;

        SELECT id INTO v_refeicao_id FROM refeicoes WHERE nome = 'Ceia - Manutenção Muscular' AND padrao = true LIMIT 1;
        IF v_refeicao_id IS NOT NULL THEN
            INSERT INTO refeicoes_dieta (id, dieta_id, refeicao_id, ordem) 
            VALUES (gen_random_uuid(), v_dieta_id, v_refeicao_id, 3);
        END IF;
    END IF;
END $$;
