package microservice.punche.institucion.service;

import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import lombok.AllArgsConstructor;
import microservice.punche.institucion.dtos.CreateInstitucionRequest;
import microservice.punche.institucion.dtos.UpdateInstitucionRequest;
import microservice.punche.institucion.model.InstitucionDetalle;
import microservice.punche.institucion.repository.InstitucionProcedureRepository;
import microservice.shared_data.exceptions.NotFoundByIdException;
import microservice.shared_data.exceptions.NotFoundException;

@Service
@AllArgsConstructor
public class InstitucionProcedureServiceImpl implements InstitucionProcedureService {

   private final InstitucionProcedureRepository repository;

   // Los COMMIT del SP están comentados: la transacción la cierra Spring
   @Override
   @Transactional
   public Long createInstitucion(CreateInstitucionRequest request) {
      return this.repository.createInstitucion(
            request.getNombre(), request.getRepresentante(), request.getDireccion(),
            request.getTelefono(), request.getCorreo(), request.getUbigeo(), request.getUsuRegistra());
   }

   @Override
   @Transactional(readOnly = true)
   public List<InstitucionDetalle> findAllInstituciones(String nombre) {
      List<InstitucionDetalle> instituciones = this.repository.findInstituciones(null, nombre).stream()
            .map(this::toModel)
            .toList();
      if (instituciones.isEmpty()) {
         throw new NotFoundException();
      }
      return instituciones;
   }

   @Override
   @Transactional(readOnly = true)
   public InstitucionDetalle findInstitucionById(Long idInstitucion) {
      return this.repository.findInstituciones(idInstitucion, null).stream()
            .findFirst()
            .map(this::toModel)
            .orElseThrow(() -> new NotFoundByIdException(idInstitucion));
   }

   @Override
   @Transactional
   public void updateInstitucion(UpdateInstitucionRequest request) {
      this.repository.updateInstitucion(
            request.getIdInstitucion(), request.getNombre(), request.getRepresentante(),
            request.getDireccion(), request.getTelefono(), request.getCorreo(), request.getUbigeo(),
            request.getUsuActualiza());
   }

   @Override
   @Transactional
   public void deleteInstitucionById(Long idInstitucion, Long usuario) {
      this.repository.deleteInstitucionById(idInstitucion, usuario);
   }

   // Las claves del cursor vienen en MAYÚSCULA
   private InstitucionDetalle toModel(Map<String, Object> row) {
      return InstitucionDetalle.builder()
            .idInstitucion(toLong(row.get("IDINSTITUCION")))
            .nombre((String) row.get("INSNOMBRE"))
            .representante((String) row.get("INSREPRESENTANTE"))
            .direccion((String) row.get("INSDIRECCION"))
            .telefono((String) row.get("INSTELEFONO1"))
            .correo((String) row.get("INSCORREO"))
            .ubigeo((String) row.get("INSUBIGEO"))
            .idDepartamento((String) row.get("ID_DEPARTAMENTO"))
            .departamento((String) row.get("DEPARTAMENTO"))
            .idProvincia((String) row.get("ID_PROVINCIA"))
            .provincia((String) row.get("PROVINCIA"))
            .idDistrito((String) row.get("ID_DISTRITO"))
            .distrito((String) row.get("DISTRITO"))
            .build();
   }

   private Long toLong(Object value) {
      return value == null ? null : ((Number) value).longValue();
   }

}
