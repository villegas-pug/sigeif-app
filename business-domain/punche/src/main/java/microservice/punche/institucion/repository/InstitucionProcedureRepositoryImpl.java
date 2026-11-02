package microservice.punche.institucion.repository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.sql.DataSource;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.simple.SimpleJdbcCall;
import org.springframework.stereotype.Repository;
import microservice.shared_data.repositories.BaseOracleRepository;

@Repository
public class InstitucionProcedureRepositoryImpl extends BaseOracleRepository
      implements InstitucionProcedureRepository {

   // Procedimiento standalone (no package)
   private static final String PROCEDURE = "PRC_INSTITUCION_CRUD";
   private static final String ACCION_CREATE = "C";
   private static final String ACCION_READ = "R";
   private static final String ACCION_UPDATE = "U";
   private static final String ACCION_DELETE = "D";
   private static final String ID_PARAM = "p_id_institucion";
   private static final String CURSOR_PARAM = "p_cursor";

   public InstitucionProcedureRepositoryImpl(JdbcTemplate jdbcTemplate, DataSource dataSource) {
      super(jdbcTemplate, dataSource);
   }

   @Override
   public Long createInstitucion(String nombre, String representante, String direccion, String telefono,
         String correo, String ubigeo, Long usuario) {
      Map<String, Object> inParams = this.buildInParams(ACCION_CREATE, null, nombre, representante,
            direccion, telefono, correo, ubigeo, usuario);

      // p_id_institucion es IN OUT: el SP genera el id; p_cursor no se abre en 'C', por eso no se lee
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
   public List<Map<String, Object>> findInstituciones(Long idInstitucion, String nombre) {
      // El SP agrega los '%' del LIKE sobre p_nombre
      Map<String, Object> inParams = this.buildInParams(ACCION_READ, idInstitucion, nombre, null, null,
            null, null, null, null);

      return this.executeProcedureAndFetchResult(PROCEDURE, inParams, CURSOR_PARAM);
   }

   @Override
   public void updateInstitucion(Long idInstitucion, String nombre, String representante, String direccion,
         String telefono, String correo, String ubigeo, Long usuario) {
      Map<String, Object> inParams = this.buildInParams(ACCION_UPDATE, idInstitucion, nombre,
            representante, direccion, telefono, correo, ubigeo, usuario);

      this.executeProcedureWithInParams(PROCEDURE, inParams);
   }

   @Override
   public void deleteInstitucionById(Long idInstitucion, Long usuario) {
      // Borrado lógico dentro del SP
      Map<String, Object> inParams = this.buildInParams(ACCION_DELETE, idInstitucion, null, null, null,
            null, null, null, usuario);

      this.executeProcedureWithInParams(PROCEDURE, inParams);
   }

   // Los 9 IN siempre presentes (null explícito)
   private Map<String, Object> buildInParams(String accion, Long idInstitucion, String nombre,
         String representante, String direccion, String telefono, String correo, String ubigeo,
         Long usuario) {
      Map<String, Object> inParams = new HashMap<>();
      inParams.put("p_accion", accion);
      inParams.put(ID_PARAM, idInstitucion);
      inParams.put("p_nombre", nombre);
      inParams.put("p_representante", representante);
      inParams.put("p_direccion", direccion);
      inParams.put("p_telefono", telefono);
      inParams.put("p_correo", correo);
      inParams.put("p_ubigeo", ubigeo);
      inParams.put("p_usuario", usuario);
      return inParams;
   }

}
