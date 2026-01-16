ALTER TABLE subscriptions ADD COLUMN IF NOT EXISTS provider_reference VARCHAR(80);
ALTER TABLE subscriptions ADD COLUMN IF NOT EXISTS checkout_url VARCHAR(500);
ALTER TABLE subscriptions ADD COLUMN IF NOT EXISTS payment_provider VARCHAR(40);
ALTER TABLE subscriptions ADD COLUMN IF NOT EXISTS status_atualizado_em TIMESTAMP;
ALTER TABLE subscriptions ADD COLUMN IF NOT EXISTS external_charge_id VARCHAR(80);

UPDATE subscriptions SET payment_provider = 'PAGSEGURO' WHERE payment_provider IS NULL;

CREATE UNIQUE INDEX IF NOT EXISTS ux_subscription_provider_reference
    ON subscriptions(provider_reference)
    WHERE provider_reference IS NOT NULL;

CREATE UNIQUE INDEX IF NOT EXISTS ux_usuarios_dietas_usuario_ativa
    ON usuarios_dietas(usuario_id)
    WHERE ativa = true;

CREATE UNIQUE INDEX IF NOT EXISTS ux_usuarios_treinos_usuario_ativo
    ON usuarios_treinos(usuario_id)
    WHERE ativo = true;
