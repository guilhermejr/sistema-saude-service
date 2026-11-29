create or replace view vw_sono_rem_medio_media_movel_8_dias as
select
    data,
    sono_rem,
    round((extract(epoch from sono_rem) / 3600.0)::numeric, 2) as sono_rem_horas,
    round(
            avg(extract(epoch from sono_rem) / 3600.0)
                over (order by data rows between 7 preceding and current row)::numeric,
            2
    ) as media_movel_8d_sono_rem_horas
from metricas
where data is not null
  and sono_rem is not null
order by data desc
limit 8;
