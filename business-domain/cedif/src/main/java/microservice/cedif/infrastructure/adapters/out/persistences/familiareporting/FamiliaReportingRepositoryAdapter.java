package microservice.cedif.infrastructure.adapters.out.persistences.familiareporting;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.sql.DataSource;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import microservice.cedif.domain.ports.out.FamiliaReportingRepositoryPort;
import microservice.shared_data.repositories.BaseOracleRepository;

@Repository
public class FamiliaReportingRepositoryAdapter extends BaseOracleRepository implements FamiliaReportingRepositoryPort {

   public FamiliaReportingRepositoryAdapter(JdbcTemplate jdbcTemplate, DataSource dataSource) {
      super(jdbcTemplate, dataSource);
   }

   @Override
   public List<Map<String, Object>> listFichaFamilia(LocalDate fechaIni, LocalDate fechaFin,
         Integer idUnidadOrganica) {
      Map<String, Object> inParams = new HashMap<>();
      inParams.put("p_fecha_ini", fechaIni != null ? java.sql.Date.valueOf(fechaIni) : null);
      inParams.put("p_fecha_fin", fechaFin != null ? java.sql.Date.valueOf(fechaFin) : null);
      // -1 equivale a todas las unidades orgánicas
      inParams.put("p_id_unidad_organica", idUnidadOrganica != null ? idUnidadOrganica : -1);
      return this.executeProcedureAndFetchResult("PRC_CEDIF_FICHA_FAMILIA_LISTAR", inParams, "p_cursor_out");
   }

   @Override
   public List<Map<String, Object>> listFamiliaTallerOcupacional(LocalDate fechaIni, LocalDate fechaFin,
         Integer idUnidadOrganica) {
      Map<String, Object> inParams = new HashMap<>();
      inParams.put("p_fecha_ini", fechaIni != null ? java.sql.Date.valueOf(fechaIni) : null);
      inParams.put("p_fecha_fin", fechaFin != null ? java.sql.Date.valueOf(fechaFin) : null);
      // -1 equivale a todas las unidades orgánicas
      inParams.put("p_id_unidad_organica", idUnidadOrganica != null ? idUnidadOrganica : -1);
      return this.executeProcedureAndFetchResult("PRC_CEDIF_TALLER_OCUPACIONAL_LISTAR", inParams, "p_cursor_out");
   }

   @Override
   public List<Map<String, Object>> listFamiliaConsejeria(LocalDate fechaIni, LocalDate fechaFin,
         Integer idUnidadOrganica) {
      Map<String, Object> inParams = new HashMap<>();
      inParams.put("p_fecha_ini", fechaIni != null ? java.sql.Date.valueOf(fechaIni) : null);
      inParams.put("p_fecha_fin", fechaFin != null ? java.sql.Date.valueOf(fechaFin) : null);
      // -1 equivale a todas las unidades orgánicas
      inParams.put("p_id_unidad_organica", idUnidadOrganica != null ? idUnidadOrganica : -1);
      return this.executeProcedureAndFetchResult("PRC_CEDIF_CONSEJERIA_FAMILIAR_LISTAR", inParams, "p_cursor_out");
   }

   @Override
   public List<Map<String, Object>> listFamiliaPatfamSesiones(LocalDate fechaIni, LocalDate fechaFin,
         Integer idUnidadOrganica) {
      Map<String, Object> inParams = new HashMap<>();
      inParams.put("p_fecha_ini", fechaIni != null ? java.sql.Date.valueOf(fechaIni) : null);
      inParams.put("p_fecha_fin", fechaFin != null ? java.sql.Date.valueOf(fechaFin) : null);
      // -1 equivale a todas las unidades orgánicas
      inParams.put("p_id_unidad_organica", idUnidadOrganica != null ? idUnidadOrganica : -1);
      return this.executeProcedureAndFetchResult("PRC_CEDIF_PATFAM_SESIONES_LISTAR", inParams, "p_cursor_out");
   }

   @Override
   public List<Map<String, Object>> listFamiliaIntervencion(LocalDate fechaIni, LocalDate fechaFin,
         Integer idUnidadOrganica) {
      Map<String, Object> inParams = new HashMap<>();
      inParams.put("p_fecha_ini", fechaIni != null ? java.sql.Date.valueOf(fechaIni) : null);
      inParams.put("p_fecha_fin", fechaFin != null ? java.sql.Date.valueOf(fechaFin) : null);
      // -1 equivale a todas las unidades orgánicas
      inParams.put("p_id_unidad_organica", idUnidadOrganica != null ? idUnidadOrganica : -1);
      return this.executeProcedureAndFetchResult("PRC_CEDIF_INTERVENCION_FAMILIAR_LISTAR", inParams,
            "p_cursor_out");
   }

   @Override
   public List<Map<String, Object>> listFamiliaCompetenciasParentales(LocalDate fechaIni, LocalDate fechaFin,
         Integer idUnidadOrganica) {
      Map<String, Object> inParams = new HashMap<>();
      inParams.put("p_fecha_ini", fechaIni != null ? java.sql.Date.valueOf(fechaIni) : null);
      inParams.put("p_fecha_fin", fechaFin != null ? java.sql.Date.valueOf(fechaFin) : null);
      // -1 equivale a todas las unidades orgánicas
      inParams.put("p_id_unidad_organica", idUnidadOrganica != null ? idUnidadOrganica : -1);
      return this.executeProcedureAndFetchResult("PRC_CEDIF_COMPETENCIAS_PARENTALES_LISTAR", inParams,
            "p_cursor_out");
   }

   @Override
   public List<Map<String, Object>> listNnaDatos(LocalDate fechaIni, LocalDate fechaFin,
         Integer idUnidadOrganica) {
      Map<String, Object> inParams = new HashMap<>();
      inParams.put("p_fecha_ini", fechaIni != null ? java.sql.Date.valueOf(fechaIni) : null);
      inParams.put("p_fecha_fin", fechaFin != null ? java.sql.Date.valueOf(fechaFin) : null);
      // -1 equivale a todas las unidades orgánicas
      inParams.put("p_id_unidad_organica", idUnidadOrganica != null ? idUnidadOrganica : -1);
      return this.executeProcedureAndFetchResult("PRC_CEDIF_NNA_LISTAR", inParams, "p_cursor_out");
   }

   @Override
   public List<Map<String, Object>> listNnaEvaluacionEducativa(LocalDate fechaIni, LocalDate fechaFin,
         Integer idUnidadOrganica) {
      Map<String, Object> inParams = new HashMap<>();
      inParams.put("p_fecha_ini", fechaIni != null ? java.sql.Date.valueOf(fechaIni) : null);
      inParams.put("p_fecha_fin", fechaFin != null ? java.sql.Date.valueOf(fechaFin) : null);
      // -1 equivale a todas las unidades orgánicas
      inParams.put("p_id_unidad_organica", idUnidadOrganica != null ? idUnidadOrganica : -1);
      return this.executeProcedureAndFetchResult("PRC_CEDIF_EVALUACION_EDUCATIVA_NNA_LISTAR", inParams,
            "p_cursor_out");
   }

   @Override
   public List<Map<String, Object>> listNnaIntervencion(LocalDate fechaIni, LocalDate fechaFin,
         Integer idUnidadOrganica) {
      Map<String, Object> inParams = new HashMap<>();
      inParams.put("p_fecha_ini", fechaIni != null ? java.sql.Date.valueOf(fechaIni) : null);
      inParams.put("p_fecha_fin", fechaFin != null ? java.sql.Date.valueOf(fechaFin) : null);
      // -1 equivale a todas las unidades orgánicas
      inParams.put("p_id_unidad_organica", idUnidadOrganica != null ? idUnidadOrganica : -1);
      return this.executeProcedureAndFetchResult("PRC_CEDIF_INTERVENCION_NNA_LISTAR", inParams, "p_cursor_out");
   }

   @Override
   public List<Map<String, Object>> listNnaPreseleccion(LocalDate fechaIni, LocalDate fechaFin,
         Integer idUnidadOrganica) {
      Map<String, Object> inParams = new HashMap<>();
      inParams.put("p_fecha_ini", fechaIni != null ? java.sql.Date.valueOf(fechaIni) : null);
      inParams.put("p_fecha_fin", fechaFin != null ? java.sql.Date.valueOf(fechaFin) : null);
      // -1 equivale a todas las unidades orgánicas
      inParams.put("p_id_unidad_organica", idUnidadOrganica != null ? idUnidadOrganica : -1);
      return this.executeProcedureAndFetchResult("PRC_CEDIF_PRESELECCION_NNA_LISTAR", inParams, "p_cursor_out");
   }

   @Override
   public List<Map<String, Object>> listNnaCotejo(LocalDate fechaIni, LocalDate fechaFin,
         Integer idUnidadOrganica) {
      Map<String, Object> inParams = new HashMap<>();
      inParams.put("p_fecha_ini", fechaIni != null ? java.sql.Date.valueOf(fechaIni) : null);
      inParams.put("p_fecha_fin", fechaFin != null ? java.sql.Date.valueOf(fechaFin) : null);
      // -1 equivale a todas las unidades orgánicas
      inParams.put("p_id_unidad_organica", idUnidadOrganica != null ? idUnidadOrganica : -1);
      return this.executeProcedureAndFetchResult("PRC_CEDIF_COTEJO_NNA_LISTAR", inParams, "p_cursor_out");
   }

   @Override
   public List<Map<String, Object>> listNnaReevaluacion(LocalDate fechaIni, LocalDate fechaFin,
         Integer idUnidadOrganica) {
      Map<String, Object> inParams = new HashMap<>();
      inParams.put("p_fecha_ini", fechaIni != null ? java.sql.Date.valueOf(fechaIni) : null);
      inParams.put("p_fecha_fin", fechaFin != null ? java.sql.Date.valueOf(fechaFin) : null);
      // -1 equivale a todas las unidades orgánicas
      inParams.put("p_id_unidad_organica", idUnidadOrganica != null ? idUnidadOrganica : -1);
      return this.executeProcedureAndFetchResult("PRC_CEDIF_REEVALUACION_NNA_LISTAR", inParams, "p_cursor_out");
   }

   @Override
   public List<Map<String, Object>> listNnaDerivacion(LocalDate fechaIni, LocalDate fechaFin,
         Integer idUnidadOrganica) {
      Map<String, Object> inParams = new HashMap<>();
      inParams.put("p_fecha_ini", fechaIni != null ? java.sql.Date.valueOf(fechaIni) : null);
      inParams.put("p_fecha_fin", fechaFin != null ? java.sql.Date.valueOf(fechaFin) : null);
      // -1 equivale a todas las unidades orgánicas
      inParams.put("p_id_unidad_organica", idUnidadOrganica != null ? idUnidadOrganica : -1);
      return this.executeProcedureAndFetchResult("PRC_CEDIF_DERIVACION_NNA_LISTAR", inParams, "p_cursor_out");
   }

}
