-- V3: Popular alimentos e refeições padrão
-- Autor: Sistema V-Shape
-- Data: 2025-01-23
-- Descrição: Inserção de alimentos com informações nutricionais e refeições padrão

-- ============================================
-- ALIMENTOS - PROTEÍNAS
-- ============================================

DO $$
DECLARE
    v_alimento_id UUID;
BEGIN
    -- Peito de Frango
    IF NOT EXISTS (SELECT 1 FROM alimentos WHERE nome = 'Peito de Frango' AND padrao = true) THEN
        INSERT INTO alimentos (id, nome, kcal_por100g, proteina_por100g, carboidrato_por100g, gordura_por100g, categoria, padrao, criado_em)
        VALUES (gen_random_uuid(), 'Peito de Frango', 165, 31.0, 0.0, 3.6, 'Proteína', true, NOW());
    END IF;

    -- Peito de Peru
    IF NOT EXISTS (SELECT 1 FROM alimentos WHERE nome = 'Peito de Peru' AND padrao = true) THEN
        INSERT INTO alimentos (id, nome, kcal_por100g, proteina_por100g, carboidrato_por100g, gordura_por100g, categoria, padrao, criado_em)
        VALUES (gen_random_uuid(), 'Peito de Peru', 135, 30.0, 0.0, 1.0, 'Proteína', true, NOW());
    END IF;

    -- Ovo Inteiro
    IF NOT EXISTS (SELECT 1 FROM alimentos WHERE nome = 'Ovo Inteiro' AND padrao = true) THEN
        INSERT INTO alimentos (id, nome, kcal_por100g, proteina_por100g, carboidrato_por100g, gordura_por100g, categoria, padrao, criado_em)
        VALUES (gen_random_uuid(), 'Ovo Inteiro', 155, 13.0, 1.1, 11.0, 'Proteína', true, NOW());
    END IF;

    -- Clara de Ovo
    IF NOT EXISTS (SELECT 1 FROM alimentos WHERE nome = 'Clara de Ovo' AND padrao = true) THEN
        INSERT INTO alimentos (id, nome, kcal_por100g, proteina_por100g, carboidrato_por100g, gordura_por100g, categoria, padrao, criado_em)
        VALUES (gen_random_uuid(), 'Clara de Ovo', 52, 11.0, 0.7, 0.2, 'Proteína', true, NOW());
    END IF;

    -- Tilápia
    IF NOT EXISTS (SELECT 1 FROM alimentos WHERE nome = 'Tilápia' AND padrao = true) THEN
        INSERT INTO alimentos (id, nome, kcal_por100g, proteina_por100g, carboidrato_por100g, gordura_por100g, categoria, padrao, criado_em)
        VALUES (gen_random_uuid(), 'Tilápia', 96, 20.0, 0.0, 1.7, 'Proteína', true, NOW());
    END IF;

    -- Salmão
    IF NOT EXISTS (SELECT 1 FROM alimentos WHERE nome = 'Salmão' AND padrao = true) THEN
        INSERT INTO alimentos (id, nome, kcal_por100g, proteina_por100g, carboidrato_por100g, gordura_por100g, categoria, padrao, criado_em)
        VALUES (gen_random_uuid(), 'Salmão', 208, 20.0, 0.0, 13.0, 'Proteína', true, NOW());
    END IF;

    -- Atum em Lata (água)
    IF NOT EXISTS (SELECT 1 FROM alimentos WHERE nome = 'Atum em Lata' AND padrao = true) THEN
        INSERT INTO alimentos (id, nome, kcal_por100g, proteina_por100g, carboidrato_por100g, gordura_por100g, categoria, padrao, criado_em)
        VALUES (gen_random_uuid(), 'Atum em Lata', 116, 26.0, 0.0, 0.8, 'Proteína', true, NOW());
    END IF;

    -- Patinho (Carne Vermelha)
    IF NOT EXISTS (SELECT 1 FROM alimentos WHERE nome = 'Patinho' AND padrao = true) THEN
        INSERT INTO alimentos (id, nome, kcal_por100g, proteina_por100g, carboidrato_por100g, gordura_por100g, categoria, padrao, criado_em)
        VALUES (gen_random_uuid(), 'Patinho', 140, 22.0, 0.0, 5.0, 'Proteína', true, NOW());
    END IF;

    -- Whey Protein
    IF NOT EXISTS (SELECT 1 FROM alimentos WHERE nome = 'Whey Protein' AND padrao = true) THEN
        INSERT INTO alimentos (id, nome, kcal_por100g, proteina_por100g, carboidrato_por100g, gordura_por100g, categoria, padrao, criado_em)
        VALUES (gen_random_uuid(), 'Whey Protein', 400, 80.0, 10.0, 5.0, 'Proteína', true, NOW());
    END IF;

    -- Tofu
    IF NOT EXISTS (SELECT 1 FROM alimentos WHERE nome = 'Tofu' AND padrao = true) THEN
        INSERT INTO alimentos (id, nome, kcal_por100g, proteina_por100g, carboidrato_por100g, gordura_por100g, categoria, padrao, criado_em)
        VALUES (gen_random_uuid(), 'Tofu', 76, 8.0, 1.9, 4.8, 'Proteína', true, NOW());
    END IF;
END $$;

-- ============================================
-- ALIMENTOS - CARBOIDRATOS
-- ============================================

DO $$
BEGIN
    -- Arroz Integral
    IF NOT EXISTS (SELECT 1 FROM alimentos WHERE nome = 'Arroz Integral' AND padrao = true) THEN
        INSERT INTO alimentos (id, nome, kcal_por100g, proteina_por100g, carboidrato_por100g, gordura_por100g, categoria, padrao, criado_em)
        VALUES (gen_random_uuid(), 'Arroz Integral', 123, 2.6, 25.6, 1.0, 'Carboidrato', true, NOW());
    END IF;

    -- Arroz Branco
    IF NOT EXISTS (SELECT 1 FROM alimentos WHERE nome = 'Arroz Branco' AND padrao = true) THEN
        INSERT INTO alimentos (id, nome, kcal_por100g, proteina_por100g, carboidrato_por100g, gordura_por100g, categoria, padrao, criado_em)
        VALUES (gen_random_uuid(), 'Arroz Branco', 130, 2.7, 28.2, 0.3, 'Carboidrato', true, NOW());
    END IF;

    -- Batata Doce
    IF NOT EXISTS (SELECT 1 FROM alimentos WHERE nome = 'Batata Doce' AND padrao = true) THEN
        INSERT INTO alimentos (id, nome, kcal_por100g, proteina_por100g, carboidrato_por100g, gordura_por100g, categoria, padrao, criado_em)
        VALUES (gen_random_uuid(), 'Batata Doce', 86, 1.6, 20.1, 0.1, 'Carboidrato', true, NOW());
    END IF;

    -- Batata Inglesa
    IF NOT EXISTS (SELECT 1 FROM alimentos WHERE nome = 'Batata Inglesa' AND padrao = true) THEN
        INSERT INTO alimentos (id, nome, kcal_por100g, proteina_por100g, carboidrato_por100g, gordura_por100g, categoria, padrao, criado_em)
        VALUES (gen_random_uuid(), 'Batata Inglesa', 77, 2.0, 17.5, 0.1, 'Carboidrato', true, NOW());
    END IF;

    -- Macarrão Integral
    IF NOT EXISTS (SELECT 1 FROM alimentos WHERE nome = 'Macarrão Integral' AND padrao = true) THEN
        INSERT INTO alimentos (id, nome, kcal_por100g, proteina_por100g, carboidrato_por100g, gordura_por100g, categoria, padrao, criado_em)
        VALUES (gen_random_uuid(), 'Macarrão Integral', 124, 5.0, 26.0, 0.5, 'Carboidrato', true, NOW());
    END IF;

    -- Pão Integral
    IF NOT EXISTS (SELECT 1 FROM alimentos WHERE nome = 'Pão Integral' AND padrao = true) THEN
        INSERT INTO alimentos (id, nome, kcal_por100g, proteina_por100g, carboidrato_por100g, gordura_por100g, categoria, padrao, criado_em)
        VALUES (gen_random_uuid(), 'Pão Integral', 247, 9.0, 49.0, 3.3, 'Carboidrato', true, NOW());
    END IF;

    -- Aveia
    IF NOT EXISTS (SELECT 1 FROM alimentos WHERE nome = 'Aveia' AND padrao = true) THEN
        INSERT INTO alimentos (id, nome, kcal_por100g, proteina_por100g, carboidrato_por100g, gordura_por100g, categoria, padrao, criado_em)
        VALUES (gen_random_uuid(), 'Aveia', 389, 13.9, 67.0, 6.9, 'Carboidrato', true, NOW());
    END IF;

    -- Quinoa
    IF NOT EXISTS (SELECT 1 FROM alimentos WHERE nome = 'Quinoa' AND padrao = true) THEN
        INSERT INTO alimentos (id, nome, kcal_por100g, proteina_por100g, carboidrato_por100g, gordura_por100g, categoria, padrao, criado_em)
        VALUES (gen_random_uuid(), 'Quinoa', 120, 4.4, 21.3, 1.9, 'Carboidrato', true, NOW());
    END IF;

    -- Tapioca
    IF NOT EXISTS (SELECT 1 FROM alimentos WHERE nome = 'Tapioca' AND padrao = true) THEN
        INSERT INTO alimentos (id, nome, kcal_por100g, proteina_por100g, carboidrato_por100g, gordura_por100g, categoria, padrao, criado_em)
        VALUES (gen_random_uuid(), 'Tapioca', 358, 0.2, 88.7, 0.0, 'Carboidrato', true, NOW());
    END IF;

    -- Mandioca
    IF NOT EXISTS (SELECT 1 FROM alimentos WHERE nome = 'Mandioca' AND padrao = true) THEN
        INSERT INTO alimentos (id, nome, kcal_por100g, proteina_por100g, carboidrato_por100g, gordura_por100g, categoria, padrao, criado_em)
        VALUES (gen_random_uuid(), 'Mandioca', 125, 0.6, 30.1, 0.3, 'Carboidrato', true, NOW());
    END IF;
END $$;

-- ============================================
-- ALIMENTOS - GORDURAS SAUDÁVEIS
-- ============================================

DO $$
BEGIN
    -- Abacate
    IF NOT EXISTS (SELECT 1 FROM alimentos WHERE nome = 'Abacate' AND padrao = true) THEN
        INSERT INTO alimentos (id, nome, kcal_por100g, proteina_por100g, carboidrato_por100g, gordura_por100g, categoria, padrao, criado_em)
        VALUES (gen_random_uuid(), 'Abacate', 160, 2.0, 8.5, 14.7, 'Gordura', true, NOW());
    END IF;

    -- Azeite de Oliva
    IF NOT EXISTS (SELECT 1 FROM alimentos WHERE nome = 'Azeite de Oliva' AND padrao = true) THEN
        INSERT INTO alimentos (id, nome, kcal_por100g, proteina_por100g, carboidrato_por100g, gordura_por100g, categoria, padrao, criado_em)
        VALUES (gen_random_uuid(), 'Azeite de Oliva', 884, 0.0, 0.0, 100.0, 'Gordura', true, NOW());
    END IF;

    -- Amendoim
    IF NOT EXISTS (SELECT 1 FROM alimentos WHERE nome = 'Amendoim' AND padrao = true) THEN
        INSERT INTO alimentos (id, nome, kcal_por100g, proteina_por100g, carboidrato_por100g, gordura_por100g, categoria, padrao, criado_em)
        VALUES (gen_random_uuid(), 'Amendoim', 567, 25.8, 16.1, 49.2, 'Gordura', true, NOW());
    END IF;

    -- Castanha do Pará
    IF NOT EXISTS (SELECT 1 FROM alimentos WHERE nome = 'Castanha do Pará' AND padrao = true) THEN
        INSERT INTO alimentos (id, nome, kcal_por100g, proteina_por100g, carboidrato_por100g, gordura_por100g, categoria, padrao, criado_em)
        VALUES (gen_random_uuid(), 'Castanha do Pará', 656, 14.3, 12.3, 66.4, 'Gordura', true, NOW());
    END IF;

    -- Amêndoas
    IF NOT EXISTS (SELECT 1 FROM alimentos WHERE nome = 'Amêndoas' AND padrao = true) THEN
        INSERT INTO alimentos (id, nome, kcal_por100g, proteina_por100g, carboidrato_por100g, gordura_por100g, categoria, padrao, criado_em)
        VALUES (gen_random_uuid(), 'Amêndoas', 579, 21.2, 21.6, 49.9, 'Gordura', true, NOW());
    END IF;

    -- Nozes
    IF NOT EXISTS (SELECT 1 FROM alimentos WHERE nome = 'Nozes' AND padrao = true) THEN
        INSERT INTO alimentos (id, nome, kcal_por100g, proteina_por100g, carboidrato_por100g, gordura_por100g, categoria, padrao, criado_em)
        VALUES (gen_random_uuid(), 'Nozes', 654, 15.2, 13.7, 65.2, 'Gordura', true, NOW());
    END IF;

    -- Pasta de Amendoim
    IF NOT EXISTS (SELECT 1 FROM alimentos WHERE nome = 'Pasta de Amendoim' AND padrao = true) THEN
        INSERT INTO alimentos (id, nome, kcal_por100g, proteina_por100g, carboidrato_por100g, gordura_por100g, categoria, padrao, criado_em)
        VALUES (gen_random_uuid(), 'Pasta de Amendoim', 588, 25.0, 20.0, 50.0, 'Gordura', true, NOW());
    END IF;
END $$;

-- ============================================
-- ALIMENTOS - VEGETAIS
-- ============================================

DO $$
BEGIN
    -- Brócolis
    IF NOT EXISTS (SELECT 1 FROM alimentos WHERE nome = 'Brócolis' AND padrao = true) THEN
        INSERT INTO alimentos (id, nome, kcal_por100g, proteina_por100g, carboidrato_por100g, gordura_por100g, categoria, padrao, criado_em)
        VALUES (gen_random_uuid(), 'Brócolis', 34, 2.8, 6.6, 0.4, 'Vegetal', true, NOW());
    END IF;

    -- Espinafre
    IF NOT EXISTS (SELECT 1 FROM alimentos WHERE nome = 'Espinafre' AND padrao = true) THEN
        INSERT INTO alimentos (id, nome, kcal_por100g, proteina_por100g, carboidrato_por100g, gordura_por100g, categoria, padrao, criado_em)
        VALUES (gen_random_uuid(), 'Espinafre', 23, 2.9, 3.6, 0.4, 'Vegetal', true, NOW());
    END IF;

    -- Couve
    IF NOT EXISTS (SELECT 1 FROM alimentos WHERE nome = 'Couve' AND padrao = true) THEN
        INSERT INTO alimentos (id, nome, kcal_por100g, proteina_por100g, carboidrato_por100g, gordura_por100g, categoria, padrao, criado_em)
        VALUES (gen_random_uuid(), 'Couve', 49, 4.3, 8.8, 0.9, 'Vegetal', true, NOW());
    END IF;

    -- Alface
    IF NOT EXISTS (SELECT 1 FROM alimentos WHERE nome = 'Alface' AND padrao = true) THEN
        INSERT INTO alimentos (id, nome, kcal_por100g, proteina_por100g, carboidrato_por100g, gordura_por100g, categoria, padrao, criado_em)
        VALUES (gen_random_uuid(), 'Alface', 14, 1.4, 2.2, 0.2, 'Vegetal', true, NOW());
    END IF;

    -- Tomate
    IF NOT EXISTS (SELECT 1 FROM alimentos WHERE nome = 'Tomate' AND padrao = true) THEN
        INSERT INTO alimentos (id, nome, kcal_por100g, proteina_por100g, carboidrato_por100g, gordura_por100g, categoria, padrao, criado_em)
        VALUES (gen_random_uuid(), 'Tomate', 18, 0.9, 3.9, 0.2, 'Vegetal', true, NOW());
    END IF;

    -- Cenoura
    IF NOT EXISTS (SELECT 1 FROM alimentos WHERE nome = 'Cenoura' AND padrao = true) THEN
        INSERT INTO alimentos (id, nome, kcal_por100g, proteina_por100g, carboidrato_por100g, gordura_por100g, categoria, padrao, criado_em)
        VALUES (gen_random_uuid(), 'Cenoura', 41, 0.9, 9.6, 0.2, 'Vegetal', true, NOW());
    END IF;

    -- Abobrinha
    IF NOT EXISTS (SELECT 1 FROM alimentos WHERE nome = 'Abobrinha' AND padrao = true) THEN
        INSERT INTO alimentos (id, nome, kcal_por100g, proteina_por100g, carboidrato_por100g, gordura_por100g, categoria, padrao, criado_em)
        VALUES (gen_random_uuid(), 'Abobrinha', 17, 1.2, 3.1, 0.3, 'Vegetal', true, NOW());
    END IF;

    -- Berinjela
    IF NOT EXISTS (SELECT 1 FROM alimentos WHERE nome = 'Berinjela' AND padrao = true) THEN
        INSERT INTO alimentos (id, nome, kcal_por100g, proteina_por100g, carboidrato_por100g, gordura_por100g, categoria, padrao, criado_em)
        VALUES (gen_random_uuid(), 'Berinjela', 25, 1.0, 5.9, 0.2, 'Vegetal', true, NOW());
    END IF;
END $$;

-- ============================================
-- ALIMENTOS - FRUTAS
-- ============================================

DO $$
BEGIN
    -- Banana
    IF NOT EXISTS (SELECT 1 FROM alimentos WHERE nome = 'Banana' AND padrao = true) THEN
        INSERT INTO alimentos (id, nome, kcal_por100g, proteina_por100g, carboidrato_por100g, gordura_por100g, categoria, padrao, criado_em)
        VALUES (gen_random_uuid(), 'Banana', 89, 1.1, 22.8, 0.3, 'Fruta', true, NOW());
    END IF;

    -- Maçã
    IF NOT EXISTS (SELECT 1 FROM alimentos WHERE nome = 'Maçã' AND padrao = true) THEN
        INSERT INTO alimentos (id, nome, kcal_por100g, proteina_por100g, carboidrato_por100g, gordura_por100g, categoria, padrao, criado_em)
        VALUES (gen_random_uuid(), 'Maçã', 52, 0.3, 13.8, 0.2, 'Fruta', true, NOW());
    END IF;

    -- Morango
    IF NOT EXISTS (SELECT 1 FROM alimentos WHERE nome = 'Morango' AND padrao = true) THEN
        INSERT INTO alimentos (id, nome, kcal_por100g, proteina_por100g, carboidrato_por100g, gordura_por100g, categoria, padrao, criado_em)
        VALUES (gen_random_uuid(), 'Morango', 32, 0.7, 7.7, 0.3, 'Fruta', true, NOW());
    END IF;

    -- Mamão
    IF NOT EXISTS (SELECT 1 FROM alimentos WHERE nome = 'Mamão' AND padrao = true) THEN
        INSERT INTO alimentos (id, nome, kcal_por100g, proteina_por100g, carboidrato_por100g, gordura_por100g, categoria, padrao, criado_em)
        VALUES (gen_random_uuid(), 'Mamão', 43, 0.5, 10.8, 0.3, 'Fruta', true, NOW());
    END IF;

    -- Melancia
    IF NOT EXISTS (SELECT 1 FROM alimentos WHERE nome = 'Melancia' AND padrao = true) THEN
        INSERT INTO alimentos (id, nome, kcal_por100g, proteina_por100g, carboidrato_por100g, gordura_por100g, categoria, padrao, criado_em)
        VALUES (gen_random_uuid(), 'Melancia', 30, 0.6, 7.6, 0.2, 'Fruta', true, NOW());
    END IF;
END $$;

-- ============================================
-- REFEIÇÕES PADRÃO
-- ============================================

DO $$
DECLARE
    v_refeicao_id UUID;
    v_alimento_id UUID;
    v_alimento_refeicao_id UUID;
BEGIN
    -- ========== CAFÉ DA MANHÃ HIPERTROFIA ==========
    IF NOT EXISTS (SELECT 1 FROM refeicoes WHERE nome = 'Café da Manhã - Hipertrofia' AND padrao = true) THEN
        v_refeicao_id := gen_random_uuid();
        INSERT INTO refeicoes (id, nome, descricao, horario_sugerido, observacoes, padrao, criada_em)
        VALUES (v_refeicao_id, 'Café da Manhã - Hipertrofia', 'Café da manhã rico em proteínas e carboidratos para ganho de massa muscular', '07:00', 'Pode substituir o pão integral por tapioca', true, NOW());

        -- Adicionar Ovos
        SELECT id INTO v_alimento_id FROM alimentos WHERE nome = 'Ovo Inteiro' AND padrao = true LIMIT 1;
        IF v_alimento_id IS NOT NULL THEN
            INSERT INTO alimentos_refeicao (id, refeicao_id, alimento_id, quantidade_gramas, calorias, proteina_gramas, carboidrato_gramas, gordura_gramas)
            VALUES (gen_random_uuid(), v_refeicao_id, v_alimento_id, 120, 186, 15.6, 1.3, 13.2);
        END IF;

        -- Adicionar Pão Integral
        SELECT id INTO v_alimento_id FROM alimentos WHERE nome = 'Pão Integral' AND padrao = true LIMIT 1;
        IF v_alimento_id IS NOT NULL THEN
            INSERT INTO alimentos_refeicao (id, refeicao_id, alimento_id, quantidade_gramas, calorias, proteina_gramas, carboidrato_gramas, gordura_gramas)
            VALUES (gen_random_uuid(), v_refeicao_id, v_alimento_id, 50, 124, 4.5, 24.5, 1.7);
        END IF;

        -- Adicionar Banana
        SELECT id INTO v_alimento_id FROM alimentos WHERE nome = 'Banana' AND padrao = true LIMIT 1;
        IF v_alimento_id IS NOT NULL THEN
            INSERT INTO alimentos_refeicao (id, refeicao_id, alimento_id, quantidade_gramas, calorias, proteina_gramas, carboidrato_gramas, gordura_gramas)
            VALUES (gen_random_uuid(), v_refeicao_id, v_alimento_id, 100, 89, 1.1, 22.8, 0.3);
        END IF;

        -- Adicionar Aveia
        SELECT id INTO v_alimento_id FROM alimentos WHERE nome = 'Aveia' AND padrao = true LIMIT 1;
        IF v_alimento_id IS NOT NULL THEN
            INSERT INTO alimentos_refeicao (id, refeicao_id, alimento_id, quantidade_gramas, calorias, proteina_gramas, carboidrato_gramas, gordura_gramas)
            VALUES (gen_random_uuid(), v_refeicao_id, v_alimento_id, 30, 117, 4.2, 20.1, 2.1);
        END IF;
    END IF;

    -- ========== ALMOÇO HIPERTROFIA ==========
    IF NOT EXISTS (SELECT 1 FROM refeicoes WHERE nome = 'Almoço - Hipertrofia' AND padrao = true) THEN
        v_refeicao_id := gen_random_uuid();
        INSERT INTO refeicoes (id, nome, descricao, horario_sugerido, observacoes, padrao, criada_em)
        VALUES (v_refeicao_id, 'Almoço - Hipertrofia', 'Almoço balanceado com alto teor proteico e carboidratos complexos', '12:00', 'Beber 500ml de água durante a refeição', true, NOW());

        -- Adicionar Peito de Frango
        SELECT id INTO v_alimento_id FROM alimentos WHERE nome = 'Peito de Frango' AND padrao = true LIMIT 1;
        IF v_alimento_id IS NOT NULL THEN
            INSERT INTO alimentos_refeicao (id, refeicao_id, alimento_id, quantidade_gramas, calorias, proteina_gramas, carboidrato_gramas, gordura_gramas)
            VALUES (gen_random_uuid(), v_refeicao_id, v_alimento_id, 150, 248, 46.5, 0.0, 5.4);
        END IF;

        -- Adicionar Arroz Integral
        SELECT id INTO v_alimento_id FROM alimentos WHERE nome = 'Arroz Integral' AND padrao = true LIMIT 1;
        IF v_alimento_id IS NOT NULL THEN
            INSERT INTO alimentos_refeicao (id, refeicao_id, alimento_id, quantidade_gramas, calorias, proteina_gramas, carboidrato_gramas, gordura_gramas)
            VALUES (gen_random_uuid(), v_refeicao_id, v_alimento_id, 150, 185, 3.9, 38.4, 1.5);
        END IF;

        -- Adicionar Batata Doce
        SELECT id INTO v_alimento_id FROM alimentos WHERE nome = 'Batata Doce' AND padrao = true LIMIT 1;
        IF v_alimento_id IS NOT NULL THEN
            INSERT INTO alimentos_refeicao (id, refeicao_id, alimento_id, quantidade_gramas, calorias, proteina_gramas, carboidrato_gramas, gordura_gramas)
            VALUES (gen_random_uuid(), v_refeicao_id, v_alimento_id, 150, 129, 2.4, 30.2, 0.2);
        END IF;

        -- Adicionar Brócolis
        SELECT id INTO v_alimento_id FROM alimentos WHERE nome = 'Brócolis' AND padrao = true LIMIT 1;
        IF v_alimento_id IS NOT NULL THEN
            INSERT INTO alimentos_refeicao (id, refeicao_id, alimento_id, quantidade_gramas, calorias, proteina_gramas, carboidrato_gramas, gordura_gramas)
            VALUES (gen_random_uuid(), v_refeicao_id, v_alimento_id, 100, 34, 2.8, 6.6, 0.4);
        END IF;

        -- Adicionar Azeite de Oliva
        SELECT id INTO v_alimento_id FROM alimentos WHERE nome = 'Azeite de Oliva' AND padrao = true LIMIT 1;
        IF v_alimento_id IS NOT NULL THEN
            INSERT INTO alimentos_refeicao (id, refeicao_id, alimento_id, quantidade_gramas, calorias, proteina_gramas, carboidrato_gramas, gordura_gramas)
            VALUES (gen_random_uuid(), v_refeicao_id, v_alimento_id, 10, 88, 0.0, 0.0, 10.0);
        END IF;
    END IF;

    -- ========== LANCHE DA TARDE ==========
    IF NOT EXISTS (SELECT 1 FROM refeicoes WHERE nome = 'Lanche da Tarde - Pré-Treino' AND padrao = true) THEN
        v_refeicao_id := gen_random_uuid();
        INSERT INTO refeicoes (id, nome, descricao, horario_sugerido, observacoes, padrao, criado_em)
        VALUES (v_refeicao_id, 'Lanche da Tarde - Pré-Treino', 'Lanche energético para consumir antes do treino', '15:00', 'Consumir 30-40 minutos antes do treino', true, NOW());

        -- Adicionar Tapioca
        SELECT id INTO v_alimento_id FROM alimentos WHERE nome = 'Tapioca' AND padrao = true LIMIT 1;
        IF v_alimento_id IS NOT NULL THEN
            INSERT INTO alimentos_refeicao (id, refeicao_id, alimento_id, quantidade_gramas, calorias, proteina_gramas, carboidrato_gramas, gordura_gramas)
            VALUES (gen_random_uuid(), v_refeicao_id, v_alimento_id, 50, 179, 0.1, 44.4, 0.0);
        END IF;

        -- Adicionar Pasta de Amendoim
        SELECT id INTO v_alimento_id FROM alimentos WHERE nome = 'Pasta de Amendoim' AND padrao = true LIMIT 1;
        IF v_alimento_id IS NOT NULL THEN
            INSERT INTO alimentos_refeicao (id, refeicao_id, alimento_id, quantidade_gramas, calorias, proteina_gramas, carboidrato_gramas, gordura_gramas)
            VALUES (gen_random_uuid(), v_refeicao_id, v_alimento_id, 20, 118, 5.0, 4.0, 10.0);
        END IF;

        -- Adicionar Banana
        SELECT id INTO v_alimento_id FROM alimentos WHERE nome = 'Banana' AND padrao = true LIMIT 1;
        IF v_alimento_id IS NOT NULL THEN
            INSERT INTO alimentos_refeicao (id, refeicao_id, alimento_id, quantidade_gramas, calorias, proteina_gramas, carboidrato_gramas, gordura_gramas)
            VALUES (gen_random_uuid(), v_refeicao_id, v_alimento_id, 100, 89, 1.1, 22.8, 0.3);
        END IF;
    END IF;

    -- ========== JANTAR EMAGRECIMENTO ==========
    IF NOT EXISTS (SELECT 1 FROM refeicoes WHERE nome = 'Jantar - Emagrecimento' AND padrao = true) THEN
        v_refeicao_id := gen_random_uuid();
        INSERT INTO refeicoes (id, nome, descricao, horario_sugerido, observacoes, padrao, criada_em)
        VALUES (v_refeicao_id, 'Jantar - Emagrecimento', 'Jantar leve com alto teor proteico e baixo carboidrato', '19:00', 'Evitar carboidratos complexos à noite', true, NOW());

        -- Adicionar Tilápia
        SELECT id INTO v_alimento_id FROM alimentos WHERE nome = 'Tilápia' AND padrao = true LIMIT 1;
        IF v_alimento_id IS NOT NULL THEN
            INSERT INTO alimentos_refeicao (id, refeicao_id, alimento_id, quantidade_gramas, calorias, proteina_gramas, carboidrato_gramas, gordura_gramas)
            VALUES (gen_random_uuid(), v_refeicao_id, v_alimento_id, 150, 144, 30.0, 0.0, 2.6);
        END IF;

        -- Adicionar Espinafre
        SELECT id INTO v_alimento_id FROM alimentos WHERE nome = 'Espinafre' AND padrao = true LIMIT 1;
        IF v_alimento_id IS NOT NULL THEN
            INSERT INTO alimentos_refeicao (id, refeicao_id, alimento_id, quantidade_gramas, calorias, proteina_gramas, carboidrato_gramas, gordura_gramas)
            VALUES (gen_random_uuid(), v_refeicao_id, v_alimento_id, 100, 23, 2.9, 3.6, 0.4);
        END IF;

        -- Adicionar Abobrinha
        SELECT id INTO v_alimento_id FROM alimentos WHERE nome = 'Abobrinha' AND padrao = true LIMIT 1;
        IF v_alimento_id IS NOT NULL THEN
            INSERT INTO alimentos_refeicao (id, refeicao_id, alimento_id, quantidade_gramas, calorias, proteina_gramas, carboidrato_gramas, gordura_gramas)
            VALUES (gen_random_uuid(), v_refeicao_id, v_alimento_id, 100, 17, 1.2, 3.1, 0.3);
        END IF;

        -- Adicionar Azeite de Oliva
        SELECT id INTO v_alimento_id FROM alimentos WHERE nome = 'Azeite de Oliva' AND padrao = true LIMIT 1;
        IF v_alimento_id IS NOT NULL THEN
            INSERT INTO alimentos_refeicao (id, refeicao_id, alimento_id, quantidade_gramas, calorias, proteina_gramas, carboidrato_gramas, gordura_gramas)
            VALUES (gen_random_uuid(), v_refeicao_id, v_alimento_id, 10, 88, 0.0, 0.0, 10.0);
        END IF;
    END IF;

    -- ========== CEIA ==========
    IF NOT EXISTS (SELECT 1 FROM refeicoes WHERE nome = 'Ceia - Manutenção Muscular' AND padrao = true) THEN
        v_refeicao_id := gen_random_uuid();
        INSERT INTO refeicoes (id, nome, descricao, horario_sugerido, observacoes, padrao, criada_em)
        VALUES (v_refeicao_id, 'Ceia - Manutenção Muscular', 'Ceia leve com proteína de absorção lenta', '22:00', 'Consumir antes de dormir para manutenção muscular', true, NOW());

        -- Adicionar Whey Protein
        SELECT id INTO v_alimento_id FROM alimentos WHERE nome = 'Whey Protein' AND padrao = true LIMIT 1;
        IF v_alimento_id IS NOT NULL THEN
            INSERT INTO alimentos_refeicao (id, refeicao_id, alimento_id, quantidade_gramas, calorias, proteina_gramas, carboidrato_gramas, gordura_gramas)
            VALUES (gen_random_uuid(), v_refeicao_id, v_alimento_id, 30, 120, 24.0, 3.0, 1.5);
        END IF;

        -- Adicionar Castanha do Pará
        SELECT id INTO v_alimento_id FROM alimentos WHERE nome = 'Castanha do Pará' AND padrao = true LIMIT 1;
        IF v_alimento_id IS NOT NULL THEN
            INSERT INTO alimentos_refeicao (id, refeicao_id, alimento_id, quantidade_gramas, calorias, proteina_gramas, carboidrato_gramas, gordura_gramas)
            VALUES (gen_random_uuid(), v_refeicao_id, v_alimento_id, 15, 98, 2.1, 1.8, 10.0);
        END IF;
    END IF;
END $$;
