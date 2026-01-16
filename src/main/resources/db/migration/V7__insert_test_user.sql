-- =========================================
-- Script de Criação de Usuário Teste
-- =========================================

-- Inserir usuário teste
-- Email: teste@vshape.com
-- Senha: test123 (hash BCrypt com 10 rounds)
INSERT INTO users (id, email, senha, nome, ativo, criado_em)
SELECT 
    '550e8400-e29b-41d4-a716-446655440000'::uuid,
    'teste@vshape.com',
    -- Hash BCrypt de "test123": $2a$10$SlVUV0RpbyBpcyBhd2Vzb21lLnNhbHQu
    '$2a$10$N9qo8uLOickgx2ZMRZoMye85e/3ZFfNs.oC9hEb7TmKlDfq48RuSe',
    'Usuário Teste',
    true,
    CURRENT_TIMESTAMP
WHERE NOT EXISTS (SELECT 1 FROM users WHERE email = 'teste@vshape.com');

-- Criar subscription FREE padrão
INSERT INTO subscriptions (id, user_id, type, status, started_at, ends_at, created_at)
SELECT
    '660e8400-e29b-41d4-a716-446655440001'::uuid,
    '550e8400-e29b-41d4-a716-446655440000'::uuid,
    'FREE',
    'ACTIVE',
    CURRENT_TIMESTAMP,
    NULL,
    CURRENT_TIMESTAMP
WHERE NOT EXISTS (
    SELECT 1 FROM subscriptions 
    WHERE user_id = '550e8400-e29b-41d4-a716-446655440000'::uuid
);
