package microservice.punche.reporting.repositories;

import java.sql.Date;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import microservice.shared_data.repositories.BaseOracleRepository;

@Repository
public class AnexosReportingRepositoryImpl extends BaseOracleRepository
        implements AnexosReportingRepository {

    private static final String CURSOR_OUT = "p_cursor_out";

    public AnexosReportingRepositoryImpl(JdbcTemplate jdbcTemplate, DataSource dataSource) {
        super(jdbcTemplate, dataSource);
    }

    @Override
    public List<Map<String, Object>> executeCapacitacionesFamiliasListar(LocalDate fechaIni, LocalDate fechaFin, Long idZona) {
        return super.executeProcedureAndFetchResult("PRC_PUNCHE_CAPACITACIONES_FAMILIAS_LISTAR",
                buildInParams(fechaIni, fechaFin, idZona), CURSOR_OUT);
    }

    @Override
    public List<Map<String, Object>> executeEmprendimientosListar(LocalDate fechaIni, LocalDate fechaFin, Long idZona) {
        return super.executeProcedureAndFetchResult("PRC_EMPRENDIMIENTOS_LISTAR",
                buildInParams(fechaIni, fechaFin, idZona), CURSOR_OUT);
    }

    @Override
    public List<Map<String, Object>> executeConductasRiesgoListar(LocalDate fechaIni, LocalDate fechaFin, Long idZona) {
        return super.executeProcedureAndFetchResult("PRC_CONDUCTAS_RIESGO_LISTAR",
                buildInParams(fechaIni, fechaFin, idZona), CURSOR_OUT);
    }

    @Override
    public List<Map<String, Object>> executeFamiliasSeguimientoListar(LocalDate fechaIni, LocalDate fechaFin, Long idZona) {
        return super.executeProcedureAndFetchResult("PRC_FAMILIAS_SEGUIMIENTO_LISTAR",
                buildInParams(fechaIni, fechaFin, idZona), CURSOR_OUT);
    }

    @Override
    public List<Map<String, Object>> executePuncheSatisfListar(LocalDate fechaIni, LocalDate fechaFin, Long idZona) {
        return super.executeProcedureAndFetchResult("PRC_PUNCHE_SATISF_LISTAR",
                buildInParams(fechaIni, fechaFin, idZona), CURSOR_OUT);
    }

    @Override
    public List<Map<String, Object>> executeReferenciaDerivacionListar(LocalDate fechaIni, LocalDate fechaFin, Long idZona) {
        return super.executeProcedureAndFetchResult("PRC_PUNCHE_REFERENCIA_DERIVACION_LISTAR",
                buildInParams(fechaIni, fechaFin, idZona), CURSOR_OUT);
    }

    @Override
    public List<Map<String, Object>> executeComposicionFamiliarListar(LocalDate fechaIni, LocalDate fechaFin, Long idZona) {
        return super.executeProcedureAndFetchResult("PRC_PUNCHE_COMPOSICION_FAMILIAR_LISTAR",
                buildInParams(fechaIni, fechaFin, idZona), CURSOR_OUT);
    }

    @Override
    public List<Map<String, Object>> executeSeguimientoProgresoListar(LocalDate fechaIni, LocalDate fechaFin, Long idZona) {
        return super.executeProcedureAndFetchResult("PRC_PUNCHE_SEGUIMIENTO_PROGRESO_LISTAR",
                buildInParams(fechaIni, fechaFin, idZona), CURSOR_OUT);
    }

    @Override
    public List<Map<String, Object>> executeFamiliasPrecalifListar(LocalDate fechaIni, LocalDate fechaFin, Long idZona) {
        return super.executeProcedureAndFetchResult("PRC_FAMILIAS_PRECALIF_LISTAR",
                buildInParams(fechaIni, fechaFin, idZona), CURSOR_OUT);
    }

    @Override
    public List<Map<String, Object>> executePuncheFfsilListar(LocalDate fechaIni, LocalDate fechaFin, Long idZona) {
        return super.executeProcedureAndFetchResult("PRC_PUNCHE_FFSIL_LISTAR",
                buildInParams(fechaIni, fechaFin, idZona), CURSOR_OUT);
    }

    @Override
    public List<Map<String, Object>> executeIdentFamiliarListar(LocalDate fechaIni, LocalDate fechaFin, Long idZona) {
        return super.executeProcedureAndFetchResult("PRC_IDENT_FAMILIAR_LISTAR",
                buildInParams(fechaIni, fechaFin, idZona), CURSOR_OUT);
    }

    @Override
    public List<Map<String, Object>> executeDiagnosticoFamiliarListar(LocalDate fechaIni, LocalDate fechaFin, Long idZona) {
        return super.executeProcedureAndFetchResult("PRC_PUNCHE_DIAGNOSTICO_FAMILIAR_LISTAR",
                buildInParams(fechaIni, fechaFin, idZona), CURSOR_OUT);
    }

    @Override
    public List<Map<String, Object>> executeTsvListar(LocalDate fechaIni, LocalDate fechaFin, Long idZona) {
        return super.executeProcedureAndFetchResult("PRC_PUNCHE_TSV_LISTAR",
                buildInParams(fechaIni, fechaFin, idZona), CURSOR_OUT);
    }

    @Override
    public List<Map<String, Object>> executePuncheCrianzaListar(LocalDate fechaIni, LocalDate fechaFin, Long idZona) {
        return super.executeProcedureAndFetchResult("PRC_PUNCHE_CRIANZA_LISTAR",
                buildInParams(fechaIni, fechaFin, idZona), CURSOR_OUT);
    }

    private Map<String, Object> buildInParams(LocalDate fechaIni, LocalDate fechaFin, Long idZona) {
        Map<String, Object> inParams = new HashMap<>();
        inParams.put("p_fecha_ini", fechaIni != null ? Date.valueOf(fechaIni) : null);
        inParams.put("p_fecha_fin", fechaFin != null ? Date.valueOf(fechaFin) : null);
        inParams.put("p_id_zona", idZona);
        return inParams;
    }

}
