-- ============================================================
--  SISTEMA DE GESTIÓN DE PAGOS - PRESTACIONES MÉDICAS
--  Script DDL MySQL · v2.0
--  22 entidades
-- ============================================================

CREATE DATABASE IF NOT EXISTS prestaciones_medicas
    CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE prestaciones_medicas;

-- ─── 1. JERARQUÍA GEOGRÁFICA ──────────────────────────────────────────────────

CREATE TABLE region (
    id_region       BIGINT AUTO_INCREMENT PRIMARY KEY,
    codigo_region   VARCHAR(10)  NOT NULL UNIQUE,
    nombre          VARCHAR(100) NOT NULL
);

CREATE TABLE ciudad (
    id_ciudad   BIGINT AUTO_INCREMENT PRIMARY KEY,
    id_region   BIGINT       NOT NULL,
    nombre      VARCHAR(100) NOT NULL,
    CONSTRAINT fk_ciudad_region FOREIGN KEY (id_region) REFERENCES region(id_region)
);

CREATE TABLE comuna (
    id_comuna       BIGINT AUTO_INCREMENT PRIMARY KEY,
    id_ciudad       BIGINT      NOT NULL,
    nombre          VARCHAR(100) NOT NULL,
    codigo_postal   VARCHAR(10),
    CONSTRAINT fk_comuna_ciudad FOREIGN KEY (id_ciudad) REFERENCES ciudad(id_ciudad)
);

-- ─── 2. PACIENTE ──────────────────────────────────────────────────────────────

CREATE TABLE paciente (
    id_paciente         BIGINT AUTO_INCREMENT PRIMARY KEY,
    rut                 VARCHAR(12)  NOT NULL UNIQUE,
    nombre              VARCHAR(100) NOT NULL,
    apellido            VARCHAR(100) NOT NULL,
    fecha_nacimiento    DATE         NOT NULL,
    email               VARCHAR(150),
    telefono            VARCHAR(20),
    id_comuna           BIGINT,
    calle               VARCHAR(150),
    numero              VARCHAR(10),
    CONSTRAINT fk_paciente_comuna FOREIGN KEY (id_comuna) REFERENCES comuna(id_comuna)
);

-- ─── 3. ISAPRE ────────────────────────────────────────────────────────────────

CREATE TABLE isapre (
    id_isapre           BIGINT AUTO_INCREMENT PRIMARY KEY,
    rut_isapre          VARCHAR(12)  NOT NULL UNIQUE,
    nombre              VARCHAR(150) NOT NULL,
    codigo_regulador    VARCHAR(20),
    id_comuna           BIGINT,
    telefono_contacto   VARCHAR(20),
    CONSTRAINT fk_isapre_comuna FOREIGN KEY (id_comuna) REFERENCES comuna(id_comuna)
);

-- ─── 4. SEGURO ────────────────────────────────────────────────────────────────

CREATE TABLE seguro (
    id_seguro               BIGINT AUTO_INCREMENT PRIMARY KEY,
    rut_seguro              VARCHAR(12)  NOT NULL UNIQUE,
    nombre_compania         VARCHAR(150) NOT NULL,
    numero_poliza_base      VARCHAR(50),
    id_comuna               BIGINT,
    telefono_contacto       VARCHAR(20),
    CONSTRAINT fk_seguro_comuna FOREIGN KEY (id_comuna) REFERENCES comuna(id_comuna)
);

-- ─── 5. AFILIACIÓN ISAPRE ─────────────────────────────────────────────────────

CREATE TABLE afiliacion_isapre (
    id_afiliacion           BIGINT AUTO_INCREMENT PRIMARY KEY,
    id_paciente             BIGINT         NOT NULL,
    id_isapre               BIGINT         NOT NULL,
    numero_contrato         VARCHAR(50)    NOT NULL UNIQUE,
    fecha_inicio            DATE           NOT NULL,
    fecha_termino           DATE,
    plan                    VARCHAR(100),
    porcentaje_cobertura    DECIMAL(5,2)   NOT NULL,
    CONSTRAINT fk_afil_paciente FOREIGN KEY (id_paciente) REFERENCES paciente(id_paciente),
    CONSTRAINT fk_afil_isapre   FOREIGN KEY (id_isapre)   REFERENCES isapre(id_isapre),
    CONSTRAINT ck_afil_cobertura CHECK (porcentaje_cobertura BETWEEN 0 AND 100)
);

-- ─── 6. PÓLIZA SEGURO ─────────────────────────────────────────────────────────

CREATE TABLE poliza_seguro (
    id_poliza               BIGINT AUTO_INCREMENT PRIMARY KEY,
    id_paciente             BIGINT         NOT NULL,
    id_seguro               BIGINT         NOT NULL,
    numero_poliza           VARCHAR(50)    NOT NULL UNIQUE,
    fecha_inicio            DATE           NOT NULL,
    fecha_vencimiento       DATE,
    monto_tope_cobertura    DECIMAL(14,2)  NOT NULL,
    porcentaje_cobertura    DECIMAL(5,2)   NOT NULL,
    estado                  VARCHAR(20)    DEFAULT 'VIGENTE',
    CONSTRAINT fk_poliza_paciente FOREIGN KEY (id_paciente) REFERENCES paciente(id_paciente),
    CONSTRAINT fk_poliza_seguro   FOREIGN KEY (id_seguro)   REFERENCES seguro(id_seguro),
    CONSTRAINT ck_poliza_estado   CHECK (estado IN ('VIGENTE','VENCIDA','CANCELADA')),
    CONSTRAINT ck_poliza_cobertura CHECK (porcentaje_cobertura BETWEEN 0 AND 100)
);

-- ─── 7. CLÍNICA ───────────────────────────────────────────────────────────────

CREATE TABLE clinica (
    id_clinica      BIGINT AUTO_INCREMENT PRIMARY KEY,
    rut_clinica     VARCHAR(12)  NOT NULL UNIQUE,
    nombre          VARCHAR(150) NOT NULL,
    id_comuna       BIGINT       NOT NULL,
    calle           VARCHAR(150),
    numero          VARCHAR(10),
    telefono        VARCHAR(20),
    CONSTRAINT fk_clinica_comuna FOREIGN KEY (id_comuna) REFERENCES comuna(id_comuna)
);

-- ─── 8. TIPO HABITACIÓN ───────────────────────────────────────────────────────

CREATE TABLE tipo_habitacion (
    id_tipo_habitacion  BIGINT AUTO_INCREMENT PRIMARY KEY,
    codigo              VARCHAR(20)   NOT NULL UNIQUE,
    descripcion         VARCHAR(100)  NOT NULL,
    valor_dia           DECIMAL(14,2) NOT NULL,
    CONSTRAINT ck_tipo_hab_valor CHECK (valor_dia >= 0)
);

-- ─── 9. HABITACIÓN ────────────────────────────────────────────────────────────

CREATE TABLE habitacion (
    id_habitacion       BIGINT AUTO_INCREMENT PRIMARY KEY,
    id_clinica          BIGINT      NOT NULL,
    id_tipo_habitacion  BIGINT      NOT NULL,
    numero_habitacion   VARCHAR(10) NOT NULL,
    piso                INT,
    estado              VARCHAR(20) DEFAULT 'DISPONIBLE',
    CONSTRAINT fk_hab_clinica    FOREIGN KEY (id_clinica)         REFERENCES clinica(id_clinica),
    CONSTRAINT fk_hab_tipo       FOREIGN KEY (id_tipo_habitacion) REFERENCES tipo_habitacion(id_tipo_habitacion),
    CONSTRAINT uq_hab_clinica    UNIQUE (id_clinica, numero_habitacion),
    CONSTRAINT ck_hab_estado     CHECK (estado IN ('DISPONIBLE','OCUPADA','MANTENCION'))
);

-- ─── 10. PRESTACIÓN ───────────────────────────────────────────────────────────

CREATE TABLE prestacion (
    id_prestacion   BIGINT AUTO_INCREMENT PRIMARY KEY,
    codigo_fonasa   VARCHAR(20)   NOT NULL UNIQUE,
    descripcion     VARCHAR(250)  NOT NULL,
    valor_base      DECIMAL(14,2) NOT NULL,
    especialidad    VARCHAR(100),
    tipo_prestacion VARCHAR(50),
    CONSTRAINT ck_prestacion_valor CHECK (valor_base >= 0)
);

-- ─── 11. HOSPITALIZACIÓN ──────────────────────────────────────────────────────

CREATE TABLE hospitalizacion (
    id_hospitalizacion  BIGINT AUTO_INCREMENT PRIMARY KEY,
    id_paciente         BIGINT      NOT NULL,
    id_clinica          BIGINT      NOT NULL,
    id_habitacion       BIGINT      NOT NULL,
    fecha_ingreso       DATE        NOT NULL,
    fecha_alta          DATE,
    dias_cama           INT         DEFAULT 0,
    diagnostico_ingreso VARCHAR(500),
    diagnostico_egreso  VARCHAR(500),
    estado              VARCHAR(20) DEFAULT 'EN_CURSO',
    CONSTRAINT fk_hosp_paciente   FOREIGN KEY (id_paciente)   REFERENCES paciente(id_paciente),
    CONSTRAINT fk_hosp_clinica    FOREIGN KEY (id_clinica)    REFERENCES clinica(id_clinica),
    CONSTRAINT fk_hosp_habitacion FOREIGN KEY (id_habitacion) REFERENCES habitacion(id_habitacion),
    CONSTRAINT ck_hosp_estado     CHECK (estado IN ('EN_CURSO','FINALIZADA','CANCELADA')),
    CONSTRAINT ck_hosp_fechas     CHECK (fecha_alta IS NULL OR fecha_alta >= fecha_ingreso)
);

-- ─── 12. DETALLE PRESTACIÓN HOSPITALIZACIÓN ───────────────────────────────────

CREATE TABLE detalle_prestacion_hosp (
    id_detalle          BIGINT AUTO_INCREMENT PRIMARY KEY,
    id_hospitalizacion  BIGINT        NOT NULL,
    id_prestacion       BIGINT        NOT NULL,
    cantidad            INT           DEFAULT 1 NOT NULL,
    valor_unitario      DECIMAL(14,2) NOT NULL,
    valor_total         DECIMAL(14,2) NOT NULL,
    fecha_realizacion   DATE          NOT NULL,
    CONSTRAINT fk_dph_hospitalizacion FOREIGN KEY (id_hospitalizacion) REFERENCES hospitalizacion(id_hospitalizacion),
    CONSTRAINT fk_dph_prestacion      FOREIGN KEY (id_prestacion)      REFERENCES prestacion(id_prestacion),
    CONSTRAINT ck_dph_cantidad        CHECK (cantidad > 0)
);

-- ─── 13. DETALLE CUENTA ───────────────────────────────────────────────────────

CREATE TABLE detalle_cuenta (
    id_cuenta               BIGINT AUTO_INCREMENT PRIMARY KEY,
    id_hospitalizacion      BIGINT        NOT NULL UNIQUE,
    subtotal_prestaciones   DECIMAL(14,2) DEFAULT 0 NOT NULL,
    subtotal_dias_cama      DECIMAL(14,2) DEFAULT 0 NOT NULL,
    subtotal_habitacion     DECIMAL(14,2) DEFAULT 0 NOT NULL,
    total_bruto             DECIMAL(14,2) DEFAULT 0 NOT NULL,
    cobertura_isapre        DECIMAL(14,2) DEFAULT 0 NOT NULL,
    cobertura_seguro        DECIMAL(14,2) DEFAULT 0 NOT NULL,
    total_paciente          DECIMAL(14,2) DEFAULT 0 NOT NULL,
    fecha_emision           DATE          NOT NULL DEFAULT (CURRENT_DATE),
    estado                  VARCHAR(20)   DEFAULT 'PENDIENTE',
    CONSTRAINT fk_cuenta_hospitalizacion FOREIGN KEY (id_hospitalizacion) REFERENCES hospitalizacion(id_hospitalizacion),
    CONSTRAINT ck_cuenta_estado CHECK (estado IN ('PENDIENTE','LIQUIDADA','PAGADA','ANULADA'))
);

-- ─── 14. EJECUTIVO ────────────────────────────────────────────────────────────

CREATE TABLE ejecutivo (
    id_ejecutivo    BIGINT AUTO_INCREMENT PRIMARY KEY,
    rut_ejecutivo   VARCHAR(12)  NOT NULL UNIQUE,
    nombre          VARCHAR(100) NOT NULL,
    apellido        VARCHAR(100) NOT NULL,
    email           VARCHAR(150),
    tipo_ejecutivo  VARCHAR(20)  NOT NULL,
    cargo           VARCHAR(100),
    id_comuna       BIGINT,
    CONSTRAINT fk_ejecutivo_comuna FOREIGN KEY (id_comuna) REFERENCES comuna(id_comuna),
    CONSTRAINT ck_ejec_tipo CHECK (tipo_ejecutivo IN ('ISAPRE','SEGURO','AMBOS'))
);

-- ─── 15. EJECUTIVO ISAPRE ─────────────────────────────────────────────────────

CREATE TABLE ejecutivo_isapre (
    id_ejecutivo_isapre BIGINT AUTO_INCREMENT PRIMARY KEY,
    id_ejecutivo        BIGINT     NOT NULL,
    id_isapre           BIGINT     NOT NULL,
    fecha_asignacion    DATE       NOT NULL DEFAULT (CURRENT_DATE),
    estado              VARCHAR(20) DEFAULT 'ACTIVO',
    CONSTRAINT fk_ejec_isapre_ejec   FOREIGN KEY (id_ejecutivo) REFERENCES ejecutivo(id_ejecutivo),
    CONSTRAINT fk_ejec_isapre_isapre FOREIGN KEY (id_isapre)    REFERENCES isapre(id_isapre),
    CONSTRAINT uq_ejec_isapre        UNIQUE (id_ejecutivo, id_isapre),
    CONSTRAINT ck_ejec_isapre_estado CHECK (estado IN ('ACTIVO','INACTIVO'))
);

-- ─── 16. EJECUTIVO SEGURO ─────────────────────────────────────────────────────

CREATE TABLE ejecutivo_seguro (
    id_ejecutivo_seguro BIGINT AUTO_INCREMENT PRIMARY KEY,
    id_ejecutivo        BIGINT     NOT NULL,
    id_seguro           BIGINT     NOT NULL,
    fecha_asignacion    DATE       NOT NULL DEFAULT (CURRENT_DATE),
    estado              VARCHAR(20) DEFAULT 'ACTIVO',
    CONSTRAINT fk_ejec_seguro_ejec   FOREIGN KEY (id_ejecutivo) REFERENCES ejecutivo(id_ejecutivo),
    CONSTRAINT fk_ejec_seguro_seguro FOREIGN KEY (id_seguro)    REFERENCES seguro(id_seguro),
    CONSTRAINT uq_ejec_seguro        UNIQUE (id_ejecutivo, id_seguro),
    CONSTRAINT ck_ejec_seguro_estado CHECK (estado IN ('ACTIVO','INACTIVO'))
);

-- ─── 17. LIQUIDACIÓN ISAPRE ───────────────────────────────────────────────────

CREATE TABLE liquidacion_isapre (
    id_liquidacion_isapre   BIGINT AUTO_INCREMENT PRIMARY KEY,
    id_cuenta               BIGINT        NOT NULL,
    id_ejecutivo_isapre     BIGINT        NOT NULL,
    id_afiliacion           BIGINT        NOT NULL,
    monto_cubierto          DECIMAL(14,2) NOT NULL,
    porcentaje_aplicado     DECIMAL(5,2)  NOT NULL,
    fecha_liquidacion       DATE          NOT NULL DEFAULT (CURRENT_DATE),
    estado                  VARCHAR(20)   DEFAULT 'APROBADA',
    observaciones           VARCHAR(500),
    CONSTRAINT fk_liq_isapre_cuenta    FOREIGN KEY (id_cuenta)           REFERENCES detalle_cuenta(id_cuenta),
    CONSTRAINT fk_liq_isapre_ejecutivo FOREIGN KEY (id_ejecutivo_isapre) REFERENCES ejecutivo_isapre(id_ejecutivo_isapre),
    CONSTRAINT fk_liq_isapre_afil      FOREIGN KEY (id_afiliacion)       REFERENCES afiliacion_isapre(id_afiliacion),
    CONSTRAINT ck_liq_isapre_estado    CHECK (estado IN ('APROBADA','RECHAZADA','REVISION')),
    CONSTRAINT ck_liq_isapre_pct       CHECK (porcentaje_aplicado BETWEEN 0 AND 100)
);

-- ─── 18. LIQUIDACIÓN SEGURO ───────────────────────────────────────────────────

CREATE TABLE liquidacion_seguro (
    id_liquidacion_seguro   BIGINT AUTO_INCREMENT PRIMARY KEY,
    id_cuenta               BIGINT        NOT NULL,
    id_ejecutivo_seguro     BIGINT        NOT NULL,
    id_poliza               BIGINT        NOT NULL,
    monto_cubierto          DECIMAL(14,2) NOT NULL,
    porcentaje_aplicado     DECIMAL(5,2)  NOT NULL,
    fecha_liquidacion       DATE          NOT NULL DEFAULT (CURRENT_DATE),
    estado                  VARCHAR(20)   DEFAULT 'APROBADA',
    observaciones           VARCHAR(500),
    CONSTRAINT fk_liq_seguro_cuenta    FOREIGN KEY (id_cuenta)           REFERENCES detalle_cuenta(id_cuenta),
    CONSTRAINT fk_liq_seguro_ejecutivo FOREIGN KEY (id_ejecutivo_seguro) REFERENCES ejecutivo_seguro(id_ejecutivo_seguro),
    CONSTRAINT fk_liq_seguro_poliza    FOREIGN KEY (id_poliza)           REFERENCES poliza_seguro(id_poliza),
    CONSTRAINT ck_liq_seguro_estado    CHECK (estado IN ('APROBADA','RECHAZADA','REVISION')),
    CONSTRAINT ck_liq_seguro_pct       CHECK (porcentaje_aplicado BETWEEN 0 AND 100)
);

-- ─── 19. PAGO ─────────────────────────────────────────────────────────────────

CREATE TABLE pago (
    id_pago             BIGINT AUTO_INCREMENT PRIMARY KEY,
    id_cuenta           BIGINT        NOT NULL,
    monto_pagado        DECIMAL(14,2) NOT NULL,
    fecha_pago          DATE          NOT NULL DEFAULT (CURRENT_DATE),
    medio_pago          VARCHAR(50),
    numero_comprobante  VARCHAR(100),
    estado              VARCHAR(20)   DEFAULT 'COMPLETADO',
    CONSTRAINT fk_pago_cuenta   FOREIGN KEY (id_cuenta) REFERENCES detalle_cuenta(id_cuenta),
    CONSTRAINT ck_pago_medio    CHECK (medio_pago IN ('EFECTIVO','TARJETA_DEBITO','TARJETA_CREDITO','TRANSFERENCIA','CHEQUE')),
    CONSTRAINT ck_pago_estado   CHECK (estado IN ('COMPLETADO','ANULADO','PENDIENTE')),
    CONSTRAINT ck_pago_monto    CHECK (monto_pagado > 0)
);

-- ─── 20. ADMINISTRADOR ────────────────────────────────────────────────────────

CREATE TABLE administrador (
    id_administrador    BIGINT AUTO_INCREMENT PRIMARY KEY,
    rut_admin           VARCHAR(12)  NOT NULL UNIQUE,
    nombre              VARCHAR(100) NOT NULL,
    apellido            VARCHAR(100) NOT NULL,
    email               VARCHAR(150) NOT NULL UNIQUE,
    perfil_acceso       VARCHAR(30)  DEFAULT 'SUPERVISOR',
    id_comuna           BIGINT,
    CONSTRAINT fk_admin_comuna    FOREIGN KEY (id_comuna) REFERENCES comuna(id_comuna),
    CONSTRAINT ck_admin_perfil    CHECK (perfil_acceso IN ('SUPER_ADMIN','SUPERVISOR','OPERADOR'))
);

-- ─── ÍNDICES ──────────────────────────────────────────────────────────────────

CREATE INDEX idx_paciente_rut        ON paciente(rut);
CREATE INDEX idx_hosp_paciente       ON hospitalizacion(id_paciente);
CREATE INDEX idx_hosp_clinica        ON hospitalizacion(id_clinica);
CREATE INDEX idx_hosp_estado         ON hospitalizacion(estado);
CREATE INDEX idx_cuenta_hosp         ON detalle_cuenta(id_hospitalizacion);
CREATE INDEX idx_cuenta_estado       ON detalle_cuenta(estado);
CREATE INDEX idx_liq_isapre_cuenta   ON liquidacion_isapre(id_cuenta);
CREATE INDEX idx_liq_seguro_cuenta   ON liquidacion_seguro(id_cuenta);
CREATE INDEX idx_pago_cuenta         ON pago(id_cuenta);
CREATE INDEX idx_afil_paciente       ON afiliacion_isapre(id_paciente);
CREATE INDEX idx_poliza_paciente     ON poliza_seguro(id_paciente);
CREATE INDEX idx_comuna_ciudad       ON comuna(id_ciudad);
CREATE INDEX idx_ciudad_region       ON ciudad(id_region);

-- ─── DATOS SEMILLA ────────────────────────────────────────────────────────────

INSERT INTO tipo_habitacion (codigo, descripcion, valor_dia) VALUES
    ('UNI_PERSONAL', 'Habitación unipersonal', 85000.00),
    ('BI_PERSONAL',  'Habitación bipersonal',  55000.00);

COMMIT;
