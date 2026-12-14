package microservice.cedif.application.services.reporting;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import lombok.AllArgsConstructor;
import microservice.cedif.domain.ports.in.reporting.FamiliaReportingServicePort;
import microservice.cedif.domain.ports.out.FamiliaReportingRepositoryPort;
import microservice.shared_data.exceptions.NotFoundException;
import microservice.shared_data.services.BaseReportingService;
import microservice.shared_data.services.ExcelTemplateOptions;

@Service
@AllArgsConstructor
public class FamiliaExcelReportingService extends BaseReportingService implements FamiliaReportingServicePort {

   // El mapeo es posicional: el orden del cursor de PRC_CEDIF_FICHA_FAMILIA_LISTAR
   // (PRE 35, DX 41, ADM 2, INT 3, salud 5; total 86) debe coincidir con las
   // columnas A..CH de la plantilla. Los datos se escriben desde la fila START_ROW (base 1).
   private static final String BASE_PATH = "templates/excel/";
   private static final String FILE_NAME = "plantilla_familia_datos.xlsx";
   private static final int START_ROW = 4;

   private final FamiliaReportingRepositoryPort repository;

   @Override
   @Transactional(readOnly = true)
   public byte[] generateFichaFamiliaExcelReport(LocalDate fechaIni, LocalDate fechaFin, Integer idUnidadOrganica) {
      if (fechaIni != null && fechaFin != null && fechaIni.isAfter(fechaFin)) {
         throw new IllegalArgumentException("fechaIni no puede ser posterior a fechaFin");
      }
      if (idUnidadOrganica != null && idUnidadOrganica < -1) {
         throw new IllegalArgumentException("idUnidadOrganica debe ser mayor o igual a -1");
      }

      List<Map<String, Object>> dataset = this.repository.listFichaFamilia(fechaIni, fechaFin, idUnidadOrganica);

      if (dataset == null || dataset.isEmpty()) {
         throw new NotFoundException();
      }

      return super.excelTemplateReportingService.generateFromTemplate(BASE_PATH, FILE_NAME,
            ExcelTemplateOptions.startingAtRow(START_ROW), dataset);
   }

   @Override
   protected String getBaseTemplatePath() {
      return "";
   }

}
