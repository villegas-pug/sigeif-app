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

   // Taller ocupacional: el orden del cursor de PRC_CEDIF_TALLER_OCUPACIONAL_LISTAR
   // (14 columnas) debe coincidir con las columnas A..N de la plantilla:
   // CENTRO_ATENCION, COD_CUIDADOR_PRINCIPAL, APELLIDO_PATERNO_CUIDADOR,
   // APELLIDO_MATERNO_CUIDADOR, NOMBRES_CUIDADOR, ANIO_INSCRIPCION, FECHA_REGISTRO,
   // PROFESIONAL_ENCARGADO_EVALUACION, MOTIVACION_TALLERES_OCUPACIONAL,
   // TALLERES_INTERES_CEDIF, TURNO_TALLER, N_VECES_CAPACITACION_TALLER,
   // MOTIVO_INGRESO_TALLER, EMPRENDIMIENTO_PERSONAL_FAMILIAR.
   // Los datos se escriben desde la fila TALLER_OCUPACIONAL_START_ROW (base 1).
   private static final String TALLER_OCUPACIONAL_FILE_NAME = "plantilla_familia_taller_ocupacional.xlsx";
   private static final int TALLER_OCUPACIONAL_START_ROW = 4;

   // Consejería familiar: el orden del cursor de PRC_CEDIF_CONSEJERIA_FAMILIAR_LISTAR
   // (13 columnas) debe coincidir con las columnas A..M de la plantilla:
   // CENTRO_ATENCION, COD_CUIDADOR_PRINCIPAL, APELLIDO_PATERNO_CUIDADOR,
   // APELLIDO_MATERNO_CUIDADOR, NOMBRES_CUIDADOR, FECHA_APLICACION_FICHA (texto DD/MM/YYYY),
   // CASO_DERIVADO_POR, TIPO_PROBLEMA_FAMILIAR, SITUACION_PROBLEMA, DIAGNOSTICO_SOCIAL,
   // DIAGNOSTICO_PSICOLOGICO, PROFESIONAL_TRABAJO_SOCIAL, PROFESIONAL_PSICOLOGIA.
   // Los datos se escriben desde la fila CONSEJERIA_START_ROW (base 1).
   private static final String CONSEJERIA_FILE_NAME = "plantilla_familia_consejeria.xlsx";
   private static final int CONSEJERIA_START_ROW = 4;

   // Plan de acción (sesiones PATFAM): el orden del cursor de PRC_CEDIF_PATFAM_SESIONES_LISTAR
   // (13 columnas) debe coincidir con las columnas A..M de la plantilla:
   // CENTRO_ATENCION, COD_CUIDADOR_PRINCIPAL, APELLIDO_PATERNO_CUIDADOR,
   // APELLIDO_MATERNO_CUIDADOR, NOMBRES_CUIDADOR, PROFESIONAL_INTERVENCION,
   // FECHA_REGISTRO_PLAN (texto DD/MM/YYYY), AREA, OBJETIVO, COMPROMISO,
   // FECHA_SESION (texto DD/MM/YYYY), N_EVALUACION, VALORIZACION.
   // Los datos se escriben desde la fila PLAN_ACCION_START_ROW (base 1).
   private static final String PLAN_ACCION_FILE_NAME = "plantilla_familia_plan_accion.xlsx";
   private static final int PLAN_ACCION_START_ROW = 4;

   // Intervención familiar: el orden del cursor de PRC_CEDIF_INTERVENCION_FAMILIAR_LISTAR
   // (11 columnas) debe coincidir con las columnas A..K de la plantilla:
   // CENTRO_ATENCION, COD_CUIDADOR_PRINCIPAL, APELLIDO_PATERNO_CUIDADOR,
   // APELLIDO_MATERNO_CUIDADOR, NOMBRES_CUIDADOR, PROFESIONAL_INTERVENCION,
   // FECHA (texto DD/MM/YYYY), INTERVENCION, TALLER, TEMA, ASISTIO ('SI'/'NO'/null).
   // Los datos se escriben desde la fila INTERVENCION_START_ROW (base 1).
   private static final String INTERVENCION_FILE_NAME = "plantilla_familia_intervencion.xlsx";
   private static final int INTERVENCION_START_ROW = 4;

   private final FamiliaReportingRepositoryPort repository;

   @Override
   @Transactional(readOnly = true)
   public byte[] generateFichaFamiliaExcelReport(LocalDate fechaIni, LocalDate fechaFin, Integer idUnidadOrganica) {
      this.validateFilters(fechaIni, fechaFin, idUnidadOrganica);

      List<Map<String, Object>> dataset = this.repository.listFichaFamilia(fechaIni, fechaFin, idUnidadOrganica);

      if (dataset == null || dataset.isEmpty()) {
         throw new NotFoundException();
      }

      return super.excelTemplateReportingService.generateFromTemplate(BASE_PATH, FILE_NAME,
            ExcelTemplateOptions.startingAtRow(START_ROW), dataset);
   }

   @Override
   @Transactional(readOnly = true)
   public byte[] generateFamiliaTallerOcupacionalExcelReport(LocalDate fechaIni, LocalDate fechaFin,
         Integer idUnidadOrganica) {
      this.validateFilters(fechaIni, fechaFin, idUnidadOrganica);

      List<Map<String, Object>> dataset = this.repository.listFamiliaTallerOcupacional(fechaIni, fechaFin,
            idUnidadOrganica);

      if (dataset == null || dataset.isEmpty()) {
         throw new NotFoundException();
      }

      return super.excelTemplateReportingService.generateFromTemplate(BASE_PATH, TALLER_OCUPACIONAL_FILE_NAME,
            ExcelTemplateOptions.startingAtRow(TALLER_OCUPACIONAL_START_ROW), dataset);
   }

   @Override
   @Transactional(readOnly = true)
   public byte[] generateFamiliaConsejeriaExcelReport(LocalDate fechaIni, LocalDate fechaFin,
         Integer idUnidadOrganica) {
      this.validateFilters(fechaIni, fechaFin, idUnidadOrganica);

      List<Map<String, Object>> dataset = this.repository.listFamiliaConsejeria(fechaIni, fechaFin,
            idUnidadOrganica);

      if (dataset == null || dataset.isEmpty()) {
         throw new NotFoundException();
      }

      return super.excelTemplateReportingService.generateFromTemplate(BASE_PATH, CONSEJERIA_FILE_NAME,
            ExcelTemplateOptions.startingAtRow(CONSEJERIA_START_ROW), dataset);
   }

   @Override
   @Transactional(readOnly = true)
   public byte[] generateFamiliaPlanAccionExcelReport(LocalDate fechaIni, LocalDate fechaFin,
         Integer idUnidadOrganica) {
      this.validateFilters(fechaIni, fechaFin, idUnidadOrganica);

      List<Map<String, Object>> dataset = this.repository.listFamiliaPatfamSesiones(fechaIni, fechaFin,
            idUnidadOrganica);

      if (dataset == null || dataset.isEmpty()) {
         throw new NotFoundException();
      }

      return super.excelTemplateReportingService.generateFromTemplate(BASE_PATH, PLAN_ACCION_FILE_NAME,
            ExcelTemplateOptions.startingAtRow(PLAN_ACCION_START_ROW), dataset);
   }

   @Override
   @Transactional(readOnly = true)
   public byte[] generateFamiliaIntervencionExcelReport(LocalDate fechaIni, LocalDate fechaFin,
         Integer idUnidadOrganica) {
      this.validateFilters(fechaIni, fechaFin, idUnidadOrganica);

      List<Map<String, Object>> dataset = this.repository.listFamiliaIntervencion(fechaIni, fechaFin,
            idUnidadOrganica);

      if (dataset == null || dataset.isEmpty()) {
         throw new NotFoundException();
      }

      return super.excelTemplateReportingService.generateFromTemplate(BASE_PATH, INTERVENCION_FILE_NAME,
            ExcelTemplateOptions.startingAtRow(INTERVENCION_START_ROW), dataset);
   }

   private void validateFilters(LocalDate fechaIni, LocalDate fechaFin, Integer idUnidadOrganica) {
      if (fechaIni != null && fechaFin != null && fechaIni.isAfter(fechaFin)) {
         throw new IllegalArgumentException("fechaIni no puede ser posterior a fechaFin");
      }
      if (idUnidadOrganica != null && idUnidadOrganica < -1) {
         throw new IllegalArgumentException("idUnidadOrganica debe ser mayor o igual a -1");
      }
   }

   @Override
   protected String getBaseTemplatePath() {
      return "";
   }

}
