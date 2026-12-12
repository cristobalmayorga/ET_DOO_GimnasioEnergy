create table socios
(
    id numeric generated always as identity primary key,

    rut varchar2(9) not null,

    nombre varchar2(50) not null,

    correo varchar2(100) not null,

    constraint uq_socio_rut unique(rut),

    constraint uq_socio_correo unique(correo)

);
drop table socios cascade constraint;
select nvl(max(id), 0) + 1 from socios;
select * from socios;
create table membresias
(
    id numeric generated always as identity primary key,

    codigo varchar2(20) not null,

    estado varchar2(15) not null,

    precio_base numeric(10) not null,

    meses numeric (10) not null,

    tipo varchar2(20) not null,

    id_socio numeric constraint fk_membresias_id_socio references socios(id) not null,

    constraint uq_membresias_codigo unique (codigo),

    constraint chk_membresias_estado_valido check (estado in ('Pendiente', 'Activa', 'Finalizada')),

    constraint chk_membresias_precio_base_valido check (precio_base >= 0),

    constraint chk_membresias_meses_valido check (meses >= 0),

    constraint chk_membresias_id_socio_valido check (id_socio > 0)

);

/* En membresias revisa a que se refiere con el tipo, porque por el momento yo no lo se */


create table plan_basico
(
    id numeric generated always as identity primary key,

    membresia_id numeric constraint fk_plan_basico_id_membresia references membresias(id) not null,

    dias_por_semana numeric(1) not null,

    acceso_casillero numeric(1) not null,

    constraint chk_plan_basico_id_membresia check (membresia_id > 0),

    constraint chk_plan_basico_dias_por_semana check (dias_por_semana between 1 and 5),

    constraint chk_plan_basico_acceso_casillero check (acceso_casillero in (1, 0))

);

create table plan_full
(
    id numeric generated always as identity primary key,

    membresia_id numeric constraint fk_plan_full_id_membresia references membresias(id) not null,

    clases_grupales numeric(2) not null,

    entrenador_personal numeric(1) not null,

    constraint chk_plan_full_id_membresia check (membresia_id > 0),

    constraint chk_plan_full_clases_grupales check (clases_grupales between 1 and 20),

    constraint chk_plan_full_entrenador_personal check (entrenador_personal in (1, 0))

);

insert into socios(rut, nombre, correo) values ('1234567-9', 'Jose manue de la Mercedes', 'juane12lito@gmail.com');

commit;

select nvl(max(id), 0) from socios;
select * from socios;

select
s.rut as rut
from socios s
where rut = 'dad';

select s.correo from socios s where s.correo = 'dada';