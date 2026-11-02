package microservice.punche.institucion.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

// Fila del cursor de PRC_INSTITUCION_CRUD (acción 'R'); no es entidad JPA
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InstitucionDetalle {

   private Long idInstitucion;
   private String nombre;
   private String representante;
   private String direccion;
   private String telefono;
   private String correo;
   private String ubigeo;
   private String idDepartamento;
   private String departamento;
   private String idProvincia;
   private String provincia;
   private String idDistrito;
   private String distrito;

}
