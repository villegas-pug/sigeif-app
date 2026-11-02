package microservice.punche.institucion.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

// Validaciones espejo de PRC_INSTITUCION_CRUD (acción 'C')
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CreateInstitucionRequest {

   @NotBlank
   @Size(max = 120)
   private String nombre;

   @Size(max = 100)
   private String representante;

   @Size(max = 500)
   private String direccion;

   @Size(max = 80)
   private String telefono;

   @Size(max = 80)
   private String correo;

   @NotBlank
   @Size(min = 6, max = 6)
   private String ubigeo;

   @NotNull
   private Long usuRegistra;

}
