-- Mesma forma das views de FC em repouso e de passos (V002): os 8 dias mais recentes
-- com a média móvel de 8 dias. Valor 0 é dia sem medição e fica de fora, para não
-- derrubar a média.
create or replace view vw_saturacao_de_oxigenio_media_movel_8_dias as
select
    data,
    saturacao_de_oxigenio,
    round(
            avg(saturacao_de_oxigenio)
                over (order by data rows between 7 preceding and current row)::numeric,
            2
    ) as media_movel_8d_saturacao_de_oxigenio
from metricas
where data is not null
  and saturacao_de_oxigenio > 0
order by data desc
limit 8;
-------------------------------------------------------------------------------
create or replace view vw_frequencia_cardiaca_media_media_movel_8_dias as
select
    data,
    frequencia_cardiaca_media,
    round(
            avg(frequencia_cardiaca_media)
                over (order by data rows between 7 preceding and current row)::numeric,
            2
    ) as media_movel_8d_fc_media
from metricas
where data is not null
  and frequencia_cardiaca_media > 0
order by data desc
limit 8;
-------------------------------------------------------------------------------
create or replace view vw_frequencia_cardiaca_ao_caminhar_media_movel_8_dias as
select
    data,
    frequencia_cardiaca_ao_caminhar_media,
    round(
            avg(frequencia_cardiaca_ao_caminhar_media)
                over (order by data rows between 7 preceding and current row)::numeric,
            2
    ) as media_movel_8d_fc_ao_caminhar
from metricas
where data is not null
  and frequencia_cardiaca_ao_caminhar_media > 0
order by data desc
limit 8;
-------------------------------------------------------------------------------
-- Sono essencial é o "núcleo" (core) do Apple Watch. Mesma forma da view de sono REM (V005).
create or replace view vw_sono_essencial_medio_media_movel_8_dias as
select
    data,
    sono_essencial,
    round((extract(epoch from sono_essencial) / 3600.0)::numeric, 2) as sono_essencial_horas,
    round(
            avg(extract(epoch from sono_essencial) / 3600.0)
                over (order by data rows between 7 preceding and current row)::numeric,
            2
    ) as media_movel_8d_sono_essencial_horas
from metricas
where data is not null
  and sono_essencial is not null
order by data desc
limit 8;
