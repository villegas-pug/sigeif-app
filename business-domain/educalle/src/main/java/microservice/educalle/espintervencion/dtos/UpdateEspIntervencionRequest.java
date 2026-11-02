package microservice.educalle.espintervencion.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class UpdateEspIntervencionRequest {

   @NotNull
   private Long idEspInterv;

   @NotBlank
   @Size(max = 150)
   private String espNombre;

   @NotBlank
   @Size(min = 6, max = 6)
   private String espUbigeo;

   @Size(max = 200)
   private String espNombreResponsable;

   @Size(max = 500)
   private String sede;

}
