alter table if exists metricas
    add column if not exists massa_magra numeric(19,2),
    add column if not exists porcentagem_gordura_corporal numeric(19,2),
    add column if not exists imc numeric(19,2);
