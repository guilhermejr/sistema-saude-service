package net.guilhermejr.sistema.saude_service.domain.repository;

import net.guilhermejr.sistema.saude_service.domain.entity.Metrica;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MetricaRepository extends JpaRepository<Metrica, Long> {

    @Query(value = "SELECT id, criado FROM metricas ORDER BY data DESC LIMIT 1", nativeQuery = true)
    Metrica mais_recente();

    @Query(value = "SELECT TO_CHAR(data, 'DD/MM') AS data, tempo_em_pe FROM vw_tempo_de_pe", nativeQuery = true)
    List<Object[]> tempo_de_pe();

    @Query(value = "SELECT TO_CHAR(data, 'DD/MM') AS data, exposicao_ao_sol FROM vw_exposicao_ao_sol", nativeQuery = true)
    List<Object[]> exposicao_ao_sol();

    @Query(value = "SELECT TO_CHAR(data, 'DD/MM') AS data, frequencia_cardiaca_em_repouso, media_movel_8d_fc_repouso FROM vw_frequencia_cardiaca_em_repouso_media_movel_8_dias", nativeQuery = true)
    List<Object[]> frequencia_cardiaca_em_repouso_media_movel_8_dias();

    @Query(value = "SELECT TO_CHAR(data, 'DD/MM') AS data, passos, media_movel_8d_passos FROM vw_passos_medios_diarios_media_movel_8_dias", nativeQuery = true)
    List<Object[]> passos_medios_diarios_media_movel_8_dias();

    @Query(value = "SELECT TO_CHAR(data, 'DD/MM') AS data, sono_profundo, sono_profundo_horas, media_movel_8d_sono_profundo_horas FROM vw_sono_profundo_medio_media_movel_8_dias", nativeQuery = true)
    List<Object[]> sono_profundo_medio_media_movel_8_dias();

    @Query(value = "SELECT TO_CHAR(data, 'DD/MM') AS data, sono_total, sono_total_horas, media_movel_8d_sono_total_horas FROM vw_sono_total_medio_media_movel_8_dias", nativeQuery = true)
    List<Object[]> sono_total_medio_media_movel_8_dias();

    @Query(value = "SELECT TO_CHAR(data, 'DD/MM') AS data, sono_rem, sono_rem_horas, media_movel_8d_sono_rem_horas FROM vw_sono_rem_medio_media_movel_8_dias", nativeQuery = true)
    List<Object[]> sono_rem_medio_media_movel_8_dias();

    @Query(value = "SELECT TO_CHAR(data, 'DD/MM') AS data, saturacao_de_oxigenio, media_movel_8d_saturacao_de_oxigenio FROM vw_saturacao_de_oxigenio_media_movel_8_dias", nativeQuery = true)
    List<Object[]> saturacao_de_oxigenio_media_movel_8_dias();

    @Query(value = "SELECT TO_CHAR(data, 'DD/MM') AS data, frequencia_cardiaca_media, media_movel_8d_fc_media FROM vw_frequencia_cardiaca_media_media_movel_8_dias", nativeQuery = true)
    List<Object[]> frequencia_cardiaca_media_media_movel_8_dias();

    @Query(value = "SELECT TO_CHAR(data, 'DD/MM') AS data, frequencia_cardiaca_ao_caminhar_media, media_movel_8d_fc_ao_caminhar FROM vw_frequencia_cardiaca_ao_caminhar_media_movel_8_dias", nativeQuery = true)
    List<Object[]> frequencia_cardiaca_ao_caminhar_media_movel_8_dias();

    @Query(value = "SELECT TO_CHAR(data, 'DD/MM') AS data, sono_essencial, sono_essencial_horas, media_movel_8d_sono_essencial_horas FROM vw_sono_essencial_medio_media_movel_8_dias", nativeQuery = true)
    List<Object[]> sono_essencial_medio_media_movel_8_dias();

    // Só os dias com aferição: sem as duas medidas a linha não entra.
    @Query(value = "SELECT TO_CHAR(data, 'DD/MM/YYYY') AS data, pa_sistolica, pa_diastolica FROM metricas WHERE pa_sistolica > 0 AND pa_diastolica > 0 ORDER BY metricas.data DESC LIMIT 8", nativeQuery = true)
    List<Object[]> ultimas_pressoes();

    // Dia sem pesagem chega com peso 0.
    @Query(value = "SELECT TO_CHAR(data, 'DD/MM/YYYY') AS data, peso FROM metricas WHERE peso > 0 ORDER BY metricas.data DESC LIMIT 8", nativeQuery = true)
    List<Object[]> ultimos_pesos();

    // Composição corporal: como o peso, só os dias com medição (vazio ou 0 fica de fora).
    @Query(value = "SELECT TO_CHAR(data, 'DD/MM/YYYY') AS data, imc FROM metricas WHERE imc > 0 ORDER BY metricas.data DESC LIMIT 8", nativeQuery = true)
    List<Object[]> ultimos_imcs();

    @Query(value = "SELECT TO_CHAR(data, 'DD/MM/YYYY') AS data, massa_magra FROM metricas WHERE massa_magra > 0 ORDER BY metricas.data DESC LIMIT 8", nativeQuery = true)
    List<Object[]> ultimas_massas_magras();

    @Query(value = "SELECT TO_CHAR(data, 'DD/MM/YYYY') AS data, porcentagem_gordura_corporal FROM metricas WHERE porcentagem_gordura_corporal > 0 ORDER BY metricas.data DESC LIMIT 8", nativeQuery = true)
    List<Object[]> ultimas_porcentagens_gordura_corporal();

}
