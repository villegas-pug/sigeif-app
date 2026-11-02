package microservice.educalle.espintervencion.repository;

import java.util.List;
import java.util.Map;

public interface EspIntervencionRepository {

   Long createEspIntervencion(String espNombre, String espUbigeo, String espNombreResponsable, String sede);

   // idEspInterv nulo lista todos los registros no eliminados
   List<Map<String, Object>> findEspIntervenciones(Long idEspInterv);

   void updateEspIntervencion(Long idEspInterv, String espNombre, String espUbigeo, String espNombreResponsable,
         String sede);

   void deleteEspIntervencionById(Long idEspInterv);
}
