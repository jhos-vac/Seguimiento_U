-- Se ejecuta después de que Hibernate crea las tablas.
-- Índice parcial: solo un período académico activo a la vez (no se puede hacer con JPA)
CREATE UNIQUE INDEX IF NOT EXISTS uq_periodo_activo
    ON periodo_academico (activo) WHERE activo;
