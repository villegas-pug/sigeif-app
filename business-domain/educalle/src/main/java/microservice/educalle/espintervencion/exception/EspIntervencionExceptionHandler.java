package microservice.educalle.espintervencion.exception;

import java.sql.SQLException;
import org.springframework.dao.DataAccessException;
import org.springframework.http.ResponseEntity;
import org.springframework.jdbc.UncategorizedSQLException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import microservice.educalle.espintervencion.controller.EspIntervencionController;
import microservice.shared_data.dtos.responses.ApiResponse;
import microservice.shared_data.enums.ApiResponseStatus;

// Traduce los errores de PRC_ESP_INTERVENCION_CRUD: -20001 no encontrado, -20003 validación, resto 500
@RestControllerAdvice(assignableTypes = EspIntervencionController.class)
public class EspIntervencionExceptionHandler {

   private static final int ORA_NOT_FOUND = 20001;
   private static final int ORA_INVALID_PARAMS = 20003;

   @ExceptionHandler(value = { DataAccessException.class })
   public ResponseEntity<?> handleDataAccessException(DataAccessException e) {
      SQLException sqlException = this.findSqlException(e);
      int errorCode = sqlException == null ? 0 : sqlException.getErrorCode();

      return switch (errorCode) {
         case ORA_NOT_FOUND -> this.buildResponse(
               ApiResponseStatus.NO_CONTENT_BY_ID.getCode(), this.extractOraMessage(sqlException));
         case ORA_INVALID_PARAMS -> this.buildResponse(
               ApiResponseStatus.BAD_REQUEST_FAIL_VALIDATION.getCode(), this.extractOraMessage(sqlException));
         default -> this.buildResponse(
               ApiResponseStatus.INTERNAL_SERVER_ERROR.getCode(),
               ApiResponseStatus.INTERNAL_SERVER_ERROR.getMessage());
      };
   }

   private SQLException findSqlException(DataAccessException e) {
      if (e instanceof UncategorizedSQLException uncategorized) {
         return uncategorized.getSQLException();
      }
      return e.getMostSpecificCause() instanceof SQLException sqlException ? sqlException : null;
   }

   // Primera línea del error Oracle sin el prefijo "ORA-xxxxx: "
   private String extractOraMessage(SQLException sqlException) {
      String raw = sqlException.getMessage() == null ? "" : sqlException.getMessage();
      return raw.lines().findFirst().orElse(raw).replaceFirst("^ORA-\\d+:\\s*", "");
   }

   private ResponseEntity<?> buildResponse(int code, String message) {
      return ResponseEntity
            .status(code)
            .body(ApiResponse.builder().code(code).message(message).build());
   }

}
