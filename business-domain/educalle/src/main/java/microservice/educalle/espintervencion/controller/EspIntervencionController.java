package microservice.educalle.espintervencion.controller;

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
import microservice.educalle.espintervencion.dtos.CreateEspIntervencionRequest;
import microservice.educalle.espintervencion.dtos.UpdateEspIntervencionRequest;
import microservice.educalle.espintervencion.model.EspIntervencion;
import microservice.educalle.espintervencion.service.EspIntervencionService;
import microservice.shared_data.dtos.responses.ApiResponse;
import microservice.shared_data.enums.ApiResponseStatus;

@RestController
@AllArgsConstructor
public class EspIntervencionController {

   private final EspIntervencionService service;

   @PostMapping(path = { "/createEspIntervencion" })
   public ResponseEntity<ApiResponse<Long>> createEspIntervencion(
         @Valid @RequestBody CreateEspIntervencionRequest request) {
      return ResponseEntity.ok(
            ApiResponse
                  .<Long>builder()
                  .message(ApiResponseStatus.SUCCESS.getMessage())
                  .data(this.service.createEspIntervencion(request))
                  .build());
   }

   @GetMapping(path = { "/findAllEspIntervenciones" })
   public ResponseEntity<ApiResponse<List<EspIntervencion>>> findAllEspIntervenciones() {
      return ResponseEntity.ok(
            ApiResponse
                  .<List<EspIntervencion>>builder()
                  .message(ApiResponseStatus.SUCCESS.getMessage())
                  .data(this.service.findAllEspIntervenciones())
                  .build());
   }

   @GetMapping(path = { "/findEspIntervencionById" })
   public ResponseEntity<ApiResponse<EspIntervencion>> findEspIntervencionById(@RequestParam Long idEspInterv) {
      return ResponseEntity.ok(
            ApiResponse
                  .<EspIntervencion>builder()
                  .message(ApiResponseStatus.SUCCESS.getMessage())
                  .data(this.service.findEspIntervencionById(idEspInterv))
                  .build());
   }

   @PutMapping(path = { "/updateEspIntervencion" })
   public ResponseEntity<?> updateEspIntervencion(@Valid @RequestBody UpdateEspIntervencionRequest request) {
      this.service.updateEspIntervencion(request);
      return ResponseEntity.ok(
            ApiResponse.builder().message(ApiResponseStatus.SUCCESS.getMessage()).build());
   }

   @DeleteMapping(path = { "/deleteEspIntervencionById/{idEspInterv}" })
   public ResponseEntity<?> deleteEspIntervencionById(@PathVariable Long idEspInterv) {
      this.service.deleteEspIntervencionById(idEspInterv);
      return ResponseEntity.ok(
            ApiResponse.builder().message(ApiResponseStatus.SUCCESS.getMessage()).build());
   }

}
