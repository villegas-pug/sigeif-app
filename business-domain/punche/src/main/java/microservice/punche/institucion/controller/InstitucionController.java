package microservice.punche.institucion.controller;

import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import microservice.punche.institucion.dtos.CreateInstitucionRequest;
import microservice.punche.institucion.dtos.UpdateInstitucionRequest;
import microservice.punche.institucion.model.InstitucionDetalle;
import microservice.punche.institucion.service.InstitucionProcedureService;
import microservice.shared_data.dtos.responses.ApiResponse;
import microservice.shared_data.enums.ApiResponseStatus;

@RestController
@AllArgsConstructor
public class InstitucionController {

   private final InstitucionProcedureService service;

   // Nota: /createInstitucion pertenece a CentroReferenciaController
   @PostMapping(path = { "/saveInstitucion" })
   public ResponseEntity<ApiResponse<Long>> saveInstitucion(
         @Valid @RequestBody CreateInstitucionRequest request) {
      return ResponseEntity.ok(
            ApiResponse
                  .<Long>builder()
                  .message(ApiResponseStatus.SUCCESS.getMessage())
                  .data(this.service.createInstitucion(request))
                  .build());
   }

   @GetMapping(path = { "/findAllInstituciones" })
   public ResponseEntity<ApiResponse<List<InstitucionDetalle>>> findAllInstituciones(
         @RequestParam(required = false) String nombre) {
      return ResponseEntity.ok(
            ApiResponse
                  .<List<InstitucionDetalle>>builder()
                  .message(ApiResponseStatus.SUCCESS.getMessage())
                  .data(this.service.findAllInstituciones(nombre))
                  .build());
   }

   @GetMapping(path = { "/findInstitucionById" })
   public ResponseEntity<ApiResponse<InstitucionDetalle>> findInstitucionById(
         @RequestParam Long idInstitucion) {
      return ResponseEntity.ok(
            ApiResponse
                  .<InstitucionDetalle>builder()
                  .message(ApiResponseStatus.SUCCESS.getMessage())
                  .data(this.service.findInstitucionById(idInstitucion))
                  .build());
   }

   @PutMapping(path = { "/updateInstitucion" })
   public ResponseEntity<ApiResponse<Void>> updateInstitucion(
         @Valid @RequestBody UpdateInstitucionRequest request) {
      this.service.updateInstitucion(request);
      return ResponseEntity.ok(
            ApiResponse.<Void>builder().message(ApiResponseStatus.SUCCESS.getMessage()).build());
   }

   @DeleteMapping(path = { "/deleteInstitucionById/{idInstitucion}" })
   public ResponseEntity<ApiResponse<Void>> deleteInstitucionById(
         @PathVariable Long idInstitucion, @RequestParam Long usuario) {
      this.service.deleteInstitucionById(idInstitucion, usuario);
      return ResponseEntity.ok(
            ApiResponse.<Void>builder().message(ApiResponseStatus.SUCCESS.getMessage()).build());
   }

}
