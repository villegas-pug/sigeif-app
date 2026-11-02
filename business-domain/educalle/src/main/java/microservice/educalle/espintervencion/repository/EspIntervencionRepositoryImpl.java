package microservice.educalle.espintervencion.repository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.sql.DataSource;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.simple.SimpleJdbcCall;
import org.springframework.stereotype.Repository;
import microservice.shared_data.enums.InabifServices;
import microservice.shared_data.repositories.BaseOracleRepository;

@Repository
public class EspIntervencionRepositoryImpl extends BaseOracleRepository implements EspIntervencionRepository {

   private static final String PROCEDURE = "PRC_ESP_INTERVENCION_CRUD";
   private static final String ACCION_CREATE = "C";
   private static final String ACCION_READ = "R";
   private static final String ACCION_UPDATE = "U";
   private static final String ACCION_DELETE = "D";
   private static final String ID_PARAM = "p_id_esp_interv";

   public EspIntervencionRepositoryImpl(JdbcTemplate jdbcTemplate, DataSource dataSource) {
      super(jdbcTemplate, dataSource);
   }

   @Override
   public Long createEspIntervencion(String espNombre, String espUbigeo, String espNombreResponsable,
         String sede) {
      Map<String, Object> inParams = this.buildInParams(ACCION_CREATE, null, espNombre, espUbigeo,
            espNombreResponsable, sede);

      // p_id_esp_interv es IN OUT numérico: se lee directo del resultado del call
      SimpleJdbcCall jdbcCall = new SimpleJdbcCall(this.jdbcTemplate).withProcedureName(PROCEDURE);
      Map<String, Object> outParams = jdbcCall.execute(inParams);

      Object id = outParams.entrySet().stream()
            .filter(entry -> ID_PARAM.equalsIgnoreCase(entry.getKey()))
            .map(Map.Entry::getValue)
            .findFirst()
            .orElse(null);
      return id == null ? null : ((Number) id).longValue();
   }

   @Override
   public List<Map<String, Object>> findEspIntervenciones(Long idEspInterv) {
      Map<String, Object> inParams = this.buildInParams(ACCION_READ, idEspInterv, null, null, null, null);

      return this.executeProcedureAndFetchResult(PROCEDURE, inParams, "p_cursor");
   }

   @Override
   public void updateEspIntervencion(Long idEspInterv, String espNombre, String espUbigeo,
         String espNombreResponsable, String sede) {
      Map<String, Object> inParams = this.buildInParams(ACCION_UPDATE, idEspInterv, espNombre, espUbigeo,
            espNombreResponsable, sede);

      this.executeProcedureWithInParams(PROCEDURE, inParams);
   }

   @Override
   public void deleteEspIntervencionById(Long idEspInterv) {
      Map<String, Object> inParams = this.buildInParams(ACCION_DELETE, idEspInterv, null, null, null, null);

      this.executeProcedureWithInParams(PROCEDURE, inParams);
   }

   // Los 7 IN siempre presentes (null explícito, p_sede no tiene DEFAULT); el servicio padre es constante de EDUCALLE
   private Map<String, Object> buildInParams(String accion, Long idEspInterv, String espNombre,
         String espUbigeo, String espNombreResponsable, String sede) {
      Map<String, Object> inParams = new HashMap<>();
      inParams.put("p_accion", accion);
      inParams.put(ID_PARAM, idEspInterv);
      inParams.put("p_esp_nombre", espNombre);
      inParams.put("p_esp_ubigeo", espUbigeo);
      inParams.put("p_esp_nombre_responsable", espNombreResponsable);
      inParams.put("p_id_servicio_padre", InabifServices.EDUCALLE.getId());
      inParams.put("p_sede", sede);
      return inParams;
   }
}
