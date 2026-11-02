package microservice.punche.institucion.exception;

import java.sql.SQLException;
import org.springframework.dao.DataAccessException;
import org.springframework.http.ResponseEntity;
import org.springframework.jdbc.UncategorizedSQLException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import microservice.punche.institucion.controller.InstitucionController;
import microservice.shared_data.dtos.responses.ApiResponse;
import microservice.shared_data.enums.ApiResponseStatus;

// Traduce los errores de PRC_INSTITUCION_CRUD: -20001 no encontrado, -20003 validación, resto 500 genérico
@RestControllerAdvice(assignableTypes = InstitucionController.class)
public class InstitucionExceptionHandler {

   private static final int ORA_NOT_FOUND = 20001;
   private static final int ORA_INVALID_PARAMS = 20003;

   @ExceptionHandler(value = { DataAccessException.class })
   public ResponseEntity<ApiResponse<Void>> handleDataAccessException(DataAccessException e) {
      SQLException sqlException = this.findSqlException(e);
      int errorCode = sqlException == null ? 0 : sqlException.getErrorCode();

      return switch (errorCode) {
         case ORA_NOT_FOUND -> this.buildResponse(
               ApiResponseStatus.NO_CONTENT_BY_ID.getCode(), this.extractOraMessage(sqlException));
         case ORA_INVALID_PARAMS -> this.buildResponse(
               ApiResponseStatus.BAD_REQUEST_FAIL_VALIDATION.getCode(), this.extractOraMessage(sqlException));
         // No se filtra el mensaje interno de Oracle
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

   // Primera línea del error Oracle sin el prefijo "ORA-xxxxx: " (mensaje funcional definido en el SP)
   private String extractOraMessage(SQLException sqlException) {
      String raw = sqlException.getMessage() == null ? "" : sqlException.getMessage();
      return raw.lines().findFirst().orElse(raw).replaceFirst("^ORA-\\d+:\\s*", "");
   }

   private ResponseEntity<ApiResponse<Void>> buildResponse(int code, String message) {
      return ResponseEntity
            .status(code)
            .body(ApiResponse.<Void>builder().code(code).message(message).build());
   }

}
