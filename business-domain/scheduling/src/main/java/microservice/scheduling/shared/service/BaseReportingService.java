package microservice.scheduling.shared.service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;

import lombok.extern.log4j.Log4j2;
import microservice.shared_data.services.BaseApachePOIReportingService;
import microservice.shared_data.services.BaseExcelTemplateReportingService;
import microservice.shared_data.services.ExcelTemplateOptions;

@Log4j2
public abstract class BaseReportingService extends BaseApachePOIReportingService {

   private final BaseExcelTemplateReportingService excelTemplateReportingService = new BaseExcelTemplateReportingService();

   protected void generateExcelFileAndSave(List<Map<String, Object>> dataSet) throws IOException {

      // * 1. Crea sufijo para nombre de archivo

      // * 2. Crea archivo
      byte[] file = super.generateDynamicExcelFile("░", dataSet);

      // * 3. Guarda archivo
      this.saveFile(file);

   }

   /**
    * Genera el reporte a partir de una plantilla `.xlsx` del módulo (en
    * `resources`) y lo guarda con el directorio y nombre del reporte.
    *
    * @param baseResourcePath ruta relativa dentro de `resources` (p. ej. `templates/excel/`).
    * @param templateFileName nombre de la plantilla (p. ej. `reporte.xlsx`).
    * @param options          posición de inserción (fila base 1).
    */
   protected void generateTemplateExcelFileAndSave(String baseResourcePath, String templateFileName,
         ExcelTemplateOptions options, List<Map<String, Object>> dataSet) throws IOException {

      byte[] file = this.excelTemplateReportingService.generateFromTemplate(baseResourcePath,
            templateFileName, options, dataSet);

      this.saveFile(file);

   }

   private void saveFile(byte[] file) throws IOException {

      // * 1. Crea directorio
      Path path = Paths.get(this.getBaseOutputPath());
      log.info(path);
      if (!Files.exists(path)) {
         Files.createDirectories(path);
      }

      // * 2. Guarda archivo (sobrescribe el existente)
      Path fullPath = Paths
            .get(this.getBaseOutputPath().concat(this.getFileName()).concat(".xlsx"));
      Files.write(fullPath, file);

   }

   protected LocalDateTime getDateTime() {
      return LocalDateTime.now();
   }

   protected String getDateTimeFormat() {
      return LocalDateTime.now().format(DateTimeFormatter.ofPattern("ddMMYYYY_HHmmss"));
   }

   protected abstract String getBaseOutputPath();

   protected abstract String getFileName();

}
