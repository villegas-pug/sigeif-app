package microservice.shared_data.exceptions;

/** Error al generar un reporte Excel a partir de una plantilla. */
public class ExcelTemplateException extends RuntimeException {

   public ExcelTemplateException(String message) {
      super(message);
   }

   public ExcelTemplateException(String message, Throwable cause) {
      super(message, cause);
   }

}
