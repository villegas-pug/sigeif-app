package microservice.educalle.espintervencion.service;

import java.util.List;
import microservice.educalle.espintervencion.dtos.CreateEspIntervencionRequest;
import microservice.educalle.espintervencion.dtos.UpdateEspIntervencionRequest;
import microservice.educalle.espintervencion.model.EspIntervencion;

public interface EspIntervencionService {

   Long createEspIntervencion(CreateEspIntervencionRequest request);

   List<EspIntervencion> findAllEspIntervenciones();

   EspIntervencion findEspIntervencionById(Long idEspInterv);

   void updateEspIntervencion(UpdateEspIntervencionRequest request);

   void deleteEspIntervencionById(Long idEspInterv);
}
