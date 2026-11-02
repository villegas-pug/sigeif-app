package microservice.punche.institucion.repository;

import java.util.List;
import java.util.Map;

public interface InstitucionProcedureRepository {

   Long createInstitucion(String nombre, String representante, String direccion, String telefono,
         String correo, String ubigeo, Long usuario);

   List<Map<String, Object>> findInstituciones(Long idInstitucion, String nombre);

   void updateInstitucion(Long idInstitucion, String nombre, String representante, String direccion,
         String telefono, String correo, String ubigeo, Long usuario);

   void deleteInstitucionById(Long idInstitucion, Long usuario);

}
