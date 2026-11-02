package microservice.educalle.espintervencion.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EspIntervencion {

   private Long idEspInterv;
   private Long idServicio;
   private String espNombre;
   private String espUbigeo;
   private String espNombreResponsable;
   private String sede;
   private Long idUnidadOrganicaPadre;
   private Long idServicioPadre;
   private Integer espEstado;
   private String idDepartamento;
   private String departamento;
   private String idProvincia;
   private String provincia;
   private String idDistrito;
   private String distrito;
}
