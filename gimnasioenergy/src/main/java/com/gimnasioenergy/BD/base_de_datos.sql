CREATE TABLE socios
(
    id NUMERIC GENERATED ALWAYS AS IDENTITY PRIMARY KEY,

    rut VARCHAR2(9) NOT NULL,

    nombre VARCHAR2(50) NOT NULL,

    correo VARCHAR2(100) NOT NULL,

    CONSTRAINT uq_socio_rut UNIQUE (rut),

    CONSTRAINT uq_socio_correo UNIQUE (correo)
);


CREATE TABLE membresias
(
    id NUMERIC GENERATED ALWAYS AS IDENTITY PRIMARY KEY,

    codigo VARCHAR2(7) NOT NULL,

    estado VARCHAR2(15) NOT NULL,

    precio_base NUMERIC(10) NOT NULL,

    meses NUMERIC(10) NOT NULL,

    tipo VARCHAR2(20) NOT NULL,

    id_socio NUMERIC CONSTRAINT fk_membresias_id_socio
    REFERENCES socios(id) NOT NULL,

    CONSTRAINT uq_membresias_codigo UNIQUE (codigo),

    CONSTRAINT chk_membresias_estado_valido
    CHECK (estado IN ('Pendiente', 'Activa', 'Finalizada')),

    CONSTRAINT chk_membresias_precio_base_valido
    CHECK (precio_base BETWEEN 10000 AND 50000),

    CONSTRAINT chk_membresias_meses_valido
    CHECK (meses BETWEEN 1 AND 12),

    CONSTRAINT chk_membresias_id_socio_valido
    CHECK (id_socio > 0),

    CONSTRAINT chk_membresias_tipo_valido
    CHECK (tipo IN ('BASICO', 'FULL'))
);


CREATE TABLE plan_basico
(
    id NUMERIC GENERATED ALWAYS AS IDENTITY PRIMARY KEY,

    membresia_id NUMERIC CONSTRAINT fk_plan_basico_id_membresia
    REFERENCES membresias(id) NOT NULL,

    dias_por_semana NUMERIC(1) NOT NULL,

    acceso_casillero NUMERIC(1) NOT NULL,

    CONSTRAINT uq_plan_basico_membresia
    UNIQUE (membresia_id),

    CONSTRAINT chk_plan_basico_id_membresia
    CHECK (membresia_id > 0),

    CONSTRAINT chk_plan_basico_dias_por_semana
    CHECK (dias_por_semana BETWEEN 1 AND 5),

    CONSTRAINT chk_plan_basico_acceso_casillero
    CHECK (acceso_casillero IN (1, 0))
);


CREATE TABLE plan_full
(
    id NUMERIC GENERATED ALWAYS AS IDENTITY PRIMARY KEY,

    membresia_id NUMERIC CONSTRAINT fk_plan_full_id_membresia
    REFERENCES membresias(id) NOT NULL,

    clases_grupales NUMERIC(2) NOT NULL,

    entrenador_personal NUMERIC(1) NOT NULL,

    CONSTRAINT uq_plan_full_membresia
    UNIQUE (membresia_id),

    CONSTRAINT chk_plan_full_id_membresia
    CHECK (membresia_id > 0),

    CONSTRAINT chk_plan_full_clases_grupales
    CHECK (clases_grupales BETWEEN 1 AND 20),

    CONSTRAINT chk_plan_full_entrenador_personal
    CHECK (entrenador_personal IN (1, 0))
);
