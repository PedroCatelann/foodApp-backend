-- Adiciona coluna created_at que estava faltando na tabela coupon_usages (herdada de BaseEntity)
ALTER TABLE coupon_usages ADD created_at DATETIME2 NOT NULL DEFAULT GETDATE();
