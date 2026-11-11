package microservice.punche.reporting.services;

import java.time.LocalDate;

public interface AnexosReportingService {

    byte[] generateCapacitacionesExcelReport(LocalDate fechaIni, LocalDate fechaFin, Long idZona);

    byte[] generateEmprendimientosExcelReport(LocalDate fechaIni, LocalDate fechaFin, Long idZona);

    byte[] generateConductasRiesgoExcelReport(LocalDate fechaIni, LocalDate fechaFin, Long idZona);

    byte[] generateSeguimientoServicioFamiliaExcelReport(LocalDate fechaIni, LocalDate fechaFin, Long idZona);

    byte[] generateCuestionarioSatisfaccionExcelReport(LocalDate fechaIni, LocalDate fechaFin, Long idZona);

    byte[] generateReferenciaDerivacionExcelReport(LocalDate fechaIni, LocalDate fechaFin, Long idZona);

    byte[] generateComposicionFamiliarExcelReport(LocalDate fechaIni, LocalDate fechaFin, Long idZona);

    byte[] generateSeguimientoProgresoExcelReport(LocalDate fechaIni, LocalDate fechaFin, Long idZona);

    byte[] generateFamiliasPreCalificacionExcelReport(LocalDate fechaIni, LocalDate fechaFin, Long idZona);

    byte[] generateFuncionamientoFamiliarFfsilExcelReport(LocalDate fechaIni, LocalDate fechaFin, Long idZona);

    byte[] generateIdentificacionFamiliarExcelReport(LocalDate fechaIni, LocalDate fechaFin, Long idZona);

    byte[] generateDiagnosticoFamiliarExcelReport(LocalDate fechaIni, LocalDate fechaFin, Long idZona);

    byte[] generateTsvExcelReport(LocalDate fechaIni, LocalDate fechaFin, Long idZona);

    byte[] generateCrianzaExcelReport(LocalDate fechaIni, LocalDate fechaFin, Long idZona);

}
