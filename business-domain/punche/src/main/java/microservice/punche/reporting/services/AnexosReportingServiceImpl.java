package microservice.punche.reporting.services;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import lombok.AllArgsConstructor;
import microservice.punche.reporting.repositories.AnexosReportingRepository;
import microservice.shared_data.exceptions.NotFoundException;
import microservice.shared_data.services.BaseReportingService;

@Service
@Transactional(readOnly = true)
@AllArgsConstructor
public class AnexosReportingServiceImpl extends BaseReportingService
        implements AnexosReportingService {

    private final AnexosReportingRepository repository;

    @Override
    public byte[] generateCapacitacionesExcelReport(LocalDate fechaIni, LocalDate fechaFin, Long idZona) {
        List<Map<String, Object>> dataset = this.repository.executeCapacitacionesFamiliasListar(fechaIni, fechaFin, idZona);
        return generateExcelReport(dataset);
    }

    @Override
    public byte[] generateEmprendimientosExcelReport(LocalDate fechaIni, LocalDate fechaFin, Long idZona) {
        List<Map<String, Object>> dataset = this.repository.executeEmprendimientosListar(fechaIni, fechaFin, idZona);
        return generateExcelReport(dataset);
    }

    @Override
    public byte[] generateConductasRiesgoExcelReport(LocalDate fechaIni, LocalDate fechaFin, Long idZona) {
        List<Map<String, Object>> dataset = this.repository.executeConductasRiesgoListar(fechaIni, fechaFin, idZona);
        return generateExcelReport(dataset);
    }

    @Override
    public byte[] generateSeguimientoServicioFamiliaExcelReport(LocalDate fechaIni, LocalDate fechaFin, Long idZona) {
        List<Map<String, Object>> dataset = this.repository.executeFamiliasSeguimientoListar(fechaIni, fechaFin, idZona);
        return generateExcelReport(dataset);
    }

    @Override
    public byte[] generateCuestionarioSatisfaccionExcelReport(LocalDate fechaIni, LocalDate fechaFin, Long idZona) {
        List<Map<String, Object>> dataset = this.repository.executePuncheSatisfListar(fechaIni, fechaFin, idZona);
        return generateExcelReport(dataset);
    }

    @Override
    public byte[] generateReferenciaDerivacionExcelReport(LocalDate fechaIni, LocalDate fechaFin, Long idZona) {
        List<Map<String, Object>> dataset = this.repository.executeReferenciaDerivacionListar(fechaIni, fechaFin, idZona);
        return generateExcelReport(dataset);
    }

    @Override
    public byte[] generateComposicionFamiliarExcelReport(LocalDate fechaIni, LocalDate fechaFin, Long idZona) {
        List<Map<String, Object>> dataset = this.repository.executeComposicionFamiliarListar(fechaIni, fechaFin, idZona);
        return generateExcelReport(dataset);
    }

    @Override
    public byte[] generateSeguimientoProgresoExcelReport(LocalDate fechaIni, LocalDate fechaFin, Long idZona) {
        List<Map<String, Object>> dataset = this.repository.executeSeguimientoProgresoListar(fechaIni, fechaFin, idZona);
        return generateExcelReport(dataset);
    }

    @Override
    public byte[] generateFamiliasPreCalificacionExcelReport(LocalDate fechaIni, LocalDate fechaFin, Long idZona) {
        List<Map<String, Object>> dataset = this.repository.executeFamiliasPrecalifListar(fechaIni, fechaFin, idZona);
        return generateExcelReport(dataset);
    }

    @Override
    public byte[] generateFuncionamientoFamiliarFfsilExcelReport(LocalDate fechaIni, LocalDate fechaFin, Long idZona) {
        List<Map<String, Object>> dataset = this.repository.executePuncheFfsilListar(fechaIni, fechaFin, idZona);
        return generateExcelReport(dataset);
    }

    @Override
    public byte[] generateIdentificacionFamiliarExcelReport(LocalDate fechaIni, LocalDate fechaFin, Long idZona) {
        List<Map<String, Object>> dataset = this.repository.executeIdentFamiliarListar(fechaIni, fechaFin, idZona);
        return generateExcelReport(dataset);
    }

    @Override
    public byte[] generateDiagnosticoFamiliarExcelReport(LocalDate fechaIni, LocalDate fechaFin, Long idZona) {
        List<Map<String, Object>> dataset = this.repository.executeDiagnosticoFamiliarListar(fechaIni, fechaFin, idZona);
        return generateExcelReport(dataset);
    }

    @Override
    public byte[] generateTsvExcelReport(LocalDate fechaIni, LocalDate fechaFin, Long idZona) {
        List<Map<String, Object>> dataset = this.repository.executeTsvListar(fechaIni, fechaFin, idZona);
        return generateExcelReport(dataset);
    }

    @Override
    public byte[] generateCrianzaExcelReport(LocalDate fechaIni, LocalDate fechaFin, Long idZona) {
        List<Map<String, Object>> dataset = this.repository.executePuncheCrianzaListar(fechaIni, fechaFin, idZona);
        return generateExcelReport(dataset);
    }

    private byte[] generateExcelReport(List<Map<String, Object>> dataset) {
        if (dataset == null || dataset.isEmpty()) {
            throw new NotFoundException();
        }

        return super.apachePOIReportingService.generateDynamicExcelFile("░", dataset);
    }

    @Override
    protected String getBaseTemplatePath() {
        return "/templates/4.reporting/";
    }

}
