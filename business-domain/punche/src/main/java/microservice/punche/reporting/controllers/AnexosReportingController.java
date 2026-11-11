package microservice.punche.reporting.controllers;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import lombok.AllArgsConstructor;
import microservice.punche.reporting.services.AnexosReportingService;
import microservice.shared_data.controller.BaseRestController;

@RestController
@AllArgsConstructor
public class AnexosReportingController extends BaseRestController {

    private static final DateTimeFormatter FILENAME_DATE_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    private final AnexosReportingService service;

    @GetMapping(path = { "/generateCapacitacionesExcelReport" })
    public ResponseEntity<byte[]> generateCapacitacionesExcelReport(
                @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fechaIni,
                @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fechaFin,
                @RequestParam(required = false) Long idZona) {

        byte[] file = this.service.generateCapacitacionesExcelReport(fechaIni, fechaFin, idZona);
        return super.buildDownloadResponseEntity(buildFilename("rpt_capacitaciones", fechaIni, fechaFin, idZona), file);
    }

    @GetMapping(path = { "/generateEmprendimientosExcelReport" })
    public ResponseEntity<byte[]> generateEmprendimientosExcelReport(
                @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fechaIni,
                @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fechaFin,
                @RequestParam(required = false) Long idZona) {

        byte[] file = this.service.generateEmprendimientosExcelReport(fechaIni, fechaFin, idZona);
        return super.buildDownloadResponseEntity(buildFilename("rpt_emprendimientos", fechaIni, fechaFin, idZona), file);
    }

    @GetMapping(path = { "/generateConductasRiesgoExcelReport" })
    public ResponseEntity<byte[]> generateConductasRiesgoExcelReport(
                @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fechaIni,
                @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fechaFin,
                @RequestParam(required = false) Long idZona) {

        byte[] file = this.service.generateConductasRiesgoExcelReport(fechaIni, fechaFin, idZona);
        return super.buildDownloadResponseEntity(buildFilename("rpt_conductas_riesgo", fechaIni, fechaFin, idZona), file);
    }

    @GetMapping(path = { "/generateSeguimientoServicioFamiliaExcelReport" })
    public ResponseEntity<byte[]> generateSeguimientoServicioFamiliaExcelReport(
                @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fechaIni,
                @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fechaFin,
                @RequestParam(required = false) Long idZona) {

        byte[] file = this.service.generateSeguimientoServicioFamiliaExcelReport(fechaIni, fechaFin, idZona);
        return super.buildDownloadResponseEntity(buildFilename("rpt_seguimiento_servicio_familia", fechaIni, fechaFin, idZona), file);
    }

    @GetMapping(path = { "/generateCuestionarioSatisfaccionExcelReport" })
    public ResponseEntity<byte[]> generateCuestionarioSatisfaccionExcelReport(
                @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fechaIni,
                @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fechaFin,
                @RequestParam(required = false) Long idZona) {

        byte[] file = this.service.generateCuestionarioSatisfaccionExcelReport(fechaIni, fechaFin, idZona);
        return super.buildDownloadResponseEntity(buildFilename("rpt_cuestionario_satisfaccion", fechaIni, fechaFin, idZona), file);
    }

    @GetMapping(path = { "/generateReferenciaDerivacionExcelReport" })
    public ResponseEntity<byte[]> generateReferenciaDerivacionExcelReport(
                @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fechaIni,
                @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fechaFin,
                @RequestParam(required = false) Long idZona) {

        byte[] file = this.service.generateReferenciaDerivacionExcelReport(fechaIni, fechaFin, idZona);
        return super.buildDownloadResponseEntity(buildFilename("rpt_referencia_derivacion", fechaIni, fechaFin, idZona), file);
    }

    @GetMapping(path = { "/generateComposicionFamiliarExcelReport" })
    public ResponseEntity<byte[]> generateComposicionFamiliarExcelReport(
                @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fechaIni,
                @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fechaFin,
                @RequestParam(required = false) Long idZona) {

        byte[] file = this.service.generateComposicionFamiliarExcelReport(fechaIni, fechaFin, idZona);
        return super.buildDownloadResponseEntity(buildFilename("rpt_composicion_familiar", fechaIni, fechaFin, idZona), file);
    }

    @GetMapping(path = { "/generateSeguimientoProgresoExcelReport" })
    public ResponseEntity<byte[]> generateSeguimientoProgresoExcelReport(
                @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fechaIni,
                @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fechaFin,
                @RequestParam(required = false) Long idZona) {

        byte[] file = this.service.generateSeguimientoProgresoExcelReport(fechaIni, fechaFin, idZona);
        return super.buildDownloadResponseEntity(buildFilename("rpt_seguimiento_progreso", fechaIni, fechaFin, idZona), file);
    }

    @GetMapping(path = { "/generateFamiliasPreCalificacionExcelReport" })
    public ResponseEntity<byte[]> generateFamiliasPreCalificacionExcelReport(
                @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fechaIni,
                @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fechaFin,
                @RequestParam(required = false) Long idZona) {

        byte[] file = this.service.generateFamiliasPreCalificacionExcelReport(fechaIni, fechaFin, idZona);
        return super.buildDownloadResponseEntity(buildFilename("rpt_familias_precalificacion", fechaIni, fechaFin, idZona), file);
    }

    @GetMapping(path = { "/generateFuncionamientoFamiliarFfsilExcelReport" })
    public ResponseEntity<byte[]> generateFuncionamientoFamiliarFfsilExcelReport(
                @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fechaIni,
                @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fechaFin,
                @RequestParam(required = false) Long idZona) {

        byte[] file = this.service.generateFuncionamientoFamiliarFfsilExcelReport(fechaIni, fechaFin, idZona);
        return super.buildDownloadResponseEntity(buildFilename("rpt_funcionamiento_familiar_ffsil", fechaIni, fechaFin, idZona), file);
    }

    @GetMapping(path = { "/generateIdentificacionFamiliarExcelReport" })
    public ResponseEntity<byte[]> generateIdentificacionFamiliarExcelReport(
                @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fechaIni,
                @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fechaFin,
                @RequestParam(required = false) Long idZona) {

        byte[] file = this.service.generateIdentificacionFamiliarExcelReport(fechaIni, fechaFin, idZona);
        return super.buildDownloadResponseEntity(buildFilename("rpt_identificacion_familiar", fechaIni, fechaFin, idZona), file);
    }

    @GetMapping(path = { "/generateDiagnosticoFamiliarExcelReport" })
    public ResponseEntity<byte[]> generateDiagnosticoFamiliarExcelReport(
                @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fechaIni,
                @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fechaFin,
                @RequestParam(required = false) Long idZona) {

        byte[] file = this.service.generateDiagnosticoFamiliarExcelReport(fechaIni, fechaFin, idZona);
        return super.buildDownloadResponseEntity(buildFilename("rpt_diagnostico_familiar", fechaIni, fechaFin, idZona), file);
    }

    @GetMapping(path = { "/generateTsvExcelReport" })
    public ResponseEntity<byte[]> generateTsvExcelReport(
                @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fechaIni,
                @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fechaFin,
                @RequestParam(required = false) Long idZona) {

        byte[] file = this.service.generateTsvExcelReport(fechaIni, fechaFin, idZona);
        return super.buildDownloadResponseEntity(buildFilename("rpt_tsv", fechaIni, fechaFin, idZona), file);
    }

    @GetMapping(path = { "/generateCrianzaExcelReport" })
    public ResponseEntity<byte[]> generateCrianzaExcelReport(
                @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fechaIni,
                @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fechaFin,
                @RequestParam(required = false) Long idZona) {

        byte[] file = this.service.generateCrianzaExcelReport(fechaIni, fechaFin, idZona);
        return super.buildDownloadResponseEntity(buildFilename("rpt_crianza", fechaIni, fechaFin, idZona), file);
    }

    private static String buildFilename(String baseName, LocalDate fechaIni, LocalDate fechaFin, Long idZona) {
        String zonaSuffix = idZona != null ? "_z" + idZona : "";

        if (fechaIni == null && fechaFin == null) {
            return baseName + zonaSuffix + "_todos.xlsx";
        }

        String ini = fechaIni != null ? fechaIni.format(FILENAME_DATE_FORMAT) : "todos";
        String fin = fechaFin != null ? fechaFin.format(FILENAME_DATE_FORMAT) : "todos";
        return baseName + zonaSuffix + "_" + ini + "_" + fin + ".xlsx";
    }

}
