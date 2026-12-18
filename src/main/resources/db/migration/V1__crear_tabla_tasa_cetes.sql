-- Tasas de rendimiento de CETES por plazo, según la subasta semanal de Banxico
CREATE TABLE tasa_cetes (
    id             BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    plazo_dias     SMALLINT      NOT NULL,
    fecha_subasta  DATE          NOT NULL,
    tasa           NUMERIC(7, 4) NOT NULL,
    creado_en      TIMESTAMPTZ   NOT NULL DEFAULT now(),

    CONSTRAINT ck_tasa_cetes_plazo CHECK (plazo_dias IN (28, 91, 182, 364)),
    CONSTRAINT uq_tasa_cetes_plazo_fecha UNIQUE (plazo_dias, fecha_subasta)
);

COMMENT ON TABLE  tasa_cetes        IS 'Tasas de CETES por plazo (fuente: Banxico SIE)';
COMMENT ON COLUMN tasa_cetes.tasa   IS 'Tasa de rendimiento anual en porcentaje, ej. 6.2100';
