alter table if exists metricas
    add column if not exists pa_sistolica integer,
    add column if not exists pa_diastolica integer;
