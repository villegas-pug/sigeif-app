package microservice.punche.institucion.service;

import java.util.List;
import microservice.punche.institucion.dtos.CreateInstitucionRequest;
import microservice.punche.institucion.dtos.UpdateInstitucionRequest;
import microservice.punche.institucion.model.InstitucionDetalle;

public interface InstitucionProcedureService {

   Long createInstitucion(CreateInstitucionRequest request);

   List<InstitucionDetalle> findAllInstituciones(String nombre);

   InstitucionDetalle findInstitucionById(Long idInstitucion);

   void updateInstitucion(UpdateInstitucionRequest request);

   void deleteInstitucionById(Long idInstitucion, Long usuario);

}
