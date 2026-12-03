package microservice.scheduling.punche.infrastructure;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import microservice.scheduling.punche.exceptions.PuncheReportNotFoundException;
import microservice.scheduling.punche.properties.PuncheRangeReportProperties;
import microservice.scheduling.shared.repository.BaseRepository;
import microservice.scheduling.shared.service.BaseReportingService;

/**
 * Caso de uso base para reportes de Punche cuyo SP recibe
 * (p_fecha_ini, p_fecha_fin, p_id_zona) y devuelve el cursor `p_cursor_out`.
 * Se consulta el historial completo (fechas nulas).
 */
public abstract class AbstractPuncheRangeReportUseCase extends BaseReportingService {

   private static final String CURSOR_OUT = "p_cursor_out";

   private final BaseRepository repository;
   private final PuncheRangeReportProperties properties;

   protected AbstractPuncheRangeReportUseCase(BaseRepository repository,
         PuncheRangeReportProperties properties) {
      this.repository = repository;
      this.properties = properties;
   }

   /** Nombre del procedimiento almacenado a ejecutar. */
   protected abstract String getProcedureName();

   protected void generateReport() throws IOException {

      // * 1. Ejecutar procedimiento almacenado (historial completo)
      Map<String, Object> inParams = new HashMap<>();
      inParams.put("p_fecha_ini", null);
      inParams.put("p_fecha_fin", null);
      inParams.put("p_id_zona", this.properties.getExcel().getIdZona());
      List<Map<String, Object>> dataset = this.repository.executeProcedureAndFetchResult(
            this.getProcedureName(), inParams, CURSOR_OUT);

      if (dataset == null || dataset.isEmpty()) {
         throw new PuncheReportNotFoundException(this.getFileName());
      }

      // * 2. Generar archivo (se sobrescribe el existente)
      super.generateExcelFileAndSave(dataset);
   }

   @Override
   protected String getBaseOutputPath() {
      return this.properties.getExcel().getOutputPath();
   }

   @Override
   protected String getFileName() {
      return this.properties.getExcel().getFileName();
   }

}
