package microservice.educalle.espintervencion.service;

import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import lombok.AllArgsConstructor;
import microservice.educalle.espintervencion.dtos.CreateEspIntervencionRequest;
import microservice.educalle.espintervencion.dtos.UpdateEspIntervencionRequest;
import microservice.educalle.espintervencion.model.EspIntervencion;
import microservice.educalle.espintervencion.repository.EspIntervencionRepository;
import microservice.shared_data.exceptions.NotFoundByIdException;
import microservice.shared_data.exceptions.NotFoundException;

@Service
@AllArgsConstructor
public class EspIntervencionServiceImpl implements EspIntervencionService {

   private final EspIntervencionRepository repository;

   // El SP maneja su propio COMMIT/ROLLBACK: C/U/D sin @Transactional
   @Override
   public Long createEspIntervencion(CreateEspIntervencionRequest request) {
      return this.repository.createEspIntervencion(
            request.getEspNombre(), request.getEspUbigeo(), request.getEspNombreResponsable(),
            request.getSede());
   }

   @Override
   @Transactional(readOnly = true)
   public List<EspIntervencion> findAllEspIntervenciones() {
      List<EspIntervencion> espIntervenciones = this.repository.findEspIntervenciones(null).stream()
            .map(this::toModel)
            .toList();
      if (espIntervenciones.isEmpty()) {
         throw new NotFoundException();
      }
      return espIntervenciones;
   }

   @Override
   @Transactional(readOnly = true)
   public EspIntervencion findEspIntervencionById(Long idEspInterv) {
      return this.repository.findEspIntervenciones(idEspInterv).stream()
            .findFirst()
            .map(this::toModel)
            .orElseThrow(() -> new NotFoundByIdException(idEspInterv));
   }

   @Override
   public void updateEspIntervencion(UpdateEspIntervencionRequest request) {
      this.repository.updateEspIntervencion(
            request.getIdEspInterv(), request.getEspNombre(), request.getEspUbigeo(),
            request.getEspNombreResponsable(), request.getSede());
   }

   @Override
   public void deleteEspIntervencionById(Long idEspInterv) {
      this.repository.deleteEspIntervencionById(idEspInterv);
   }

   private EspIntervencion toModel(Map<String, Object> row) {
      return EspIntervencion.builder()
            .idEspInterv(toLong(row.get("ID_ESP_INTERV")))
            .idServicio(toLong(row.get("ID_SERVICIO")))
            .espNombre((String) row.get("ESP_NOMBRE"))
            .espUbigeo((String) row.get("ESP_UBIGEO"))
            .espNombreResponsable((String) row.get("ESP_NOMBRE_RESPONSABLE"))
            .sede((String) row.get("SEDE"))
            .idUnidadOrganicaPadre(toLong(row.get("ID_UNIDADORGANICA_PADRE")))
            .idServicioPadre(toLong(row.get("ID_SERVICIO_PADRE")))
            .espEstado(toInteger(row.get("ESP_ESTADO")))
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

   private Integer toInteger(Object value) {
      return value == null ? null : ((Number) value).intValue();
   }
}
