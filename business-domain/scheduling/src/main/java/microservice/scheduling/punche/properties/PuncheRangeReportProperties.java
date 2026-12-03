package microservice.scheduling.punche.properties;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

/**
 * Propiedades base de los reportes programados de Punche que ejecutan un SP con
 * rango de fechas y zona (p_fecha_ini, p_fecha_fin, p_id_zona).
 * Cada reporte hereda esta clase y define solo su prefijo
 * `schedulers.punche.<clave>.report`.
 */
@Getter
@Setter
public abstract class PuncheRangeReportProperties {

   @Valid
   private ExcelConfig excel = new ExcelConfig();

   @Data
   public static class ExcelConfig {

      private boolean enabled;

      @NotBlank(message = "¡Ruta base es requerida!")
      private String outputPath;

      @NotBlank(message = "¡Nombre de archivo es requerido!")
      private String fileName;

      @NotBlank(message = "¡Expresión cron es requerida!")
      private String cron;

      @NotNull(message = "¡Id de zona es requerido!")
      private Integer idZona;

   }

}
