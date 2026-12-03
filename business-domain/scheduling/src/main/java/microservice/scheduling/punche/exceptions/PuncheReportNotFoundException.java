package microservice.scheduling.punche.exceptions;

/**
 * Se lanza cuando el SP de un reporte programado de Punche no devuelve datos.
 */
public class PuncheReportNotFoundException extends RuntimeException {

   private static final String MESSAGE_TEMPLATE = "¡Datos para el reporte `%s` no encontrados!";

   public PuncheReportNotFoundException(String reportName) {
      super(String.format(MESSAGE_TEMPLATE, reportName));
   }

}
