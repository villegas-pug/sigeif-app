package microservice.cedif.infrastructure.adapters.in.web.controllers.reporting;

import java.time.LocalDate;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import lombok.AllArgsConstructor;
import microservice.cedif.domain.ports.in.reporting.FamiliaReportingServicePort;
import microservice.shared_data.controller.BaseRestController;

@RestController
@AllArgsConstructor
public class FamiliaReportingController extends BaseRestController {

   private final FamiliaReportingServicePort service;

   @GetMapping(path = { "/generateFichaFamiliaExcelReport" })
   public ResponseEntity<byte[]> generateFichaFamiliaExcelReport(
         @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fechaIni,
         @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fechaFin,
         @RequestParam(required = false) Integer idUnidadOrganica) {

      byte[] reporting = this.service.generateFichaFamiliaExcelReport(fechaIni, fechaFin, idUnidadOrganica);

      return super.buildDownloadResponseEntity("ficha_familia_cedif.xlsx", reporting);
   }

   @GetMapping(path = { "/generateFamiliaTallerOcupacionalExcelReport" })
   public ResponseEntity<byte[]> generateFamiliaTallerOcupacionalExcelReport(
         @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fechaIni,
         @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fechaFin,
         @RequestParam(required = false) Integer idUnidadOrganica) {

      byte[] reporting = this.service.generateFamiliaTallerOcupacionalExcelReport(fechaIni, fechaFin,
            idUnidadOrganica);

      return super.buildDownloadResponseEntity("familia_taller_ocupacional_cedif.xlsx", reporting);
   }

   @GetMapping(path = { "/generateFamiliaConsejeriaExcelReport" })
   public ResponseEntity<byte[]> generateFamiliaConsejeriaExcelReport(
         @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fechaIni,
         @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fechaFin,
         @RequestParam(required = false) Integer idUnidadOrganica) {

      byte[] reporting = this.service.generateFamiliaConsejeriaExcelReport(fechaIni, fechaFin, idUnidadOrganica);

      return super.buildDownloadResponseEntity("familia_consejeria_cedif.xlsx", reporting);
   }

   @GetMapping(path = { "/generateFamiliaPlanAccionExcelReport" })
   public ResponseEntity<byte[]> generateFamiliaPlanAccionExcelReport(
         @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fechaIni,
         @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fechaFin,
         @RequestParam(required = false) Integer idUnidadOrganica) {

      byte[] reporting = this.service.generateFamiliaPlanAccionExcelReport(fechaIni, fechaFin, idUnidadOrganica);

      return super.buildDownloadResponseEntity("familia_plan_accion_cedif.xlsx", reporting);
   }

   @GetMapping(path = { "/generateFamiliaIntervencionExcelReport" })
   public ResponseEntity<byte[]> generateFamiliaIntervencionExcelReport(
         @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fechaIni,
         @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fechaFin,
         @RequestParam(required = false) Integer idUnidadOrganica) {

      byte[] reporting = this.service.generateFamiliaIntervencionExcelReport(fechaIni, fechaFin, idUnidadOrganica);

      return super.buildDownloadResponseEntity("familia_intervencion_cedif.xlsx", reporting);
   }

   @GetMapping(path = { "/generateFamiliaCompetenciasParentalesExcelReport" })
   public ResponseEntity<byte[]> generateFamiliaCompetenciasParentalesExcelReport(
         @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fechaIni,
         @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fechaFin,
         @RequestParam(required = false) Integer idUnidadOrganica) {

      byte[] reporting = this.service.generateFamiliaCompetenciasParentalesExcelReport(fechaIni, fechaFin,
            idUnidadOrganica);

      return super.buildDownloadResponseEntity("familia_competencias_parentales_cedif.xlsx", reporting);
   }

   @GetMapping(path = { "/generateNnaDatosExcelReport" })
   public ResponseEntity<byte[]> generateNnaDatosExcelReport(
         @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fechaIni,
         @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fechaFin,
         @RequestParam(required = false) Integer idUnidadOrganica) {

      byte[] reporting = this.service.generateNnaDatosExcelReport(fechaIni, fechaFin, idUnidadOrganica);

      return super.buildDownloadResponseEntity("nna_datos_cedif.xlsx", reporting);
   }

   @GetMapping(path = { "/generateNnaEvaluacionEducativaExcelReport" })
   public ResponseEntity<byte[]> generateNnaEvaluacionEducativaExcelReport(
         @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fechaIni,
         @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fechaFin,
         @RequestParam(required = false) Integer idUnidadOrganica) {

      byte[] reporting = this.service.generateNnaEvaluacionEducativaExcelReport(fechaIni, fechaFin,
            idUnidadOrganica);

      return super.buildDownloadResponseEntity("nna_evaluacion_educativa_cedif.xlsx", reporting);
   }

   @GetMapping(path = { "/generateNnaIntervencionExcelReport" })
   public ResponseEntity<byte[]> generateNnaIntervencionExcelReport(
         @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fechaIni,
         @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fechaFin,
         @RequestParam(required = false) Integer idUnidadOrganica) {

      byte[] reporting = this.service.generateNnaIntervencionExcelReport(fechaIni, fechaFin, idUnidadOrganica);

      return super.buildDownloadResponseEntity("nna_intervencion_cedif.xlsx", reporting);
   }

   @GetMapping(path = { "/generateNnaPreseleccionExcelReport" })
   public ResponseEntity<byte[]> generateNnaPreseleccionExcelReport(
         @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fechaIni,
         @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fechaFin,
         @RequestParam(required = false) Integer idUnidadOrganica) {

      byte[] reporting = this.service.generateNnaPreseleccionExcelReport(fechaIni, fechaFin, idUnidadOrganica);

      return super.buildDownloadResponseEntity("nna_preseleccion_cedif.xlsx", reporting);
   }

   @GetMapping(path = { "/generateNnaCotejoExcelReport" })
   public ResponseEntity<byte[]> generateNnaCotejoExcelReport(
         @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fechaIni,
         @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fechaFin,
         @RequestParam(required = false) Integer idUnidadOrganica) {

      byte[] reporting = this.service.generateNnaCotejoExcelReport(fechaIni, fechaFin, idUnidadOrganica);

      return super.buildDownloadResponseEntity("nna_cotejo_cedif.xlsx", reporting);
   }

   @GetMapping(path = { "/generateNnaReevaluacionExcelReport" })
   public ResponseEntity<byte[]> generateNnaReevaluacionExcelReport(
         @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fechaIni,
         @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fechaFin,
         @RequestParam(required = false) Integer idUnidadOrganica) {

      byte[] reporting = this.service.generateNnaReevaluacionExcelReport(fechaIni, fechaFin, idUnidadOrganica);

      return super.buildDownloadResponseEntity("nna_reevaluacion_cedif.xlsx", reporting);
   }

   @GetMapping(path = { "/generateNnaDerivacionExcelReport" })
   public ResponseEntity<byte[]> generateNnaDerivacionExcelReport(
         @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fechaIni,
         @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fechaFin,
         @RequestParam(required = false) Integer idUnidadOrganica) {

      byte[] reporting = this.service.generateNnaDerivacionExcelReport(fechaIni, fechaFin, idUnidadOrganica);

      return super.buildDownloadResponseEntity("nna_derivacion_cedif.xlsx", reporting);
   }

}
