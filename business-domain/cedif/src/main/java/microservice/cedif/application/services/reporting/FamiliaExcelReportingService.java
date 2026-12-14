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

   // Competencias parentales: el orden del cursor de PRC_CEDIF_COMPETENCIAS_PARENTALES_LISTAR
   // (34 columnas) debe coincidir con las columnas A..AH de la plantilla:
   // CENTRO_ATENCION, COD_CUIDADOR_PRINCIPAL, APELLIDO_PATERNO_CUIDADOR,
   // APELLIDO_MATERNO_CUIDADOR, NOMBRES_CUIDADOR, ANIO_EVALUACION, PERIODO_EVALUACION,
   // FECHA_APLICACION_COMPETENCIAS (texto), PROFESIONAL_EVALUACION,
   // COMP_VINC_01..05, COMP_PROT_01..05, COMP_FORM_01..05, COMP_REFL_01..05 (4 grupos x 5),
   // RESULTADO_VINCULARES, RESULTADO_PROTECTORAS, RESULTADO_FORMATIVAS,
   // RESULTADO_REFLEXIVAS, RESULTADO_TOTAL.
   // Los datos se escriben desde la fila COMPETENCIAS_PARENTALES_START_ROW (base 1).
   private static final String COMPETENCIAS_PARENTALES_FILE_NAME = "plantilla_familia_competencias_parentales.xlsx";
   private static final int COMPETENCIAS_PARENTALES_START_ROW = 4;

   // Datos de NNA: el orden del cursor de PRC_CEDIF_NNA_LISTAR (52 columnas) debe
   // coincidir con las columnas A..AZ de la plantilla. Agrupado por bloques:
   // - Cuidador/registro: CENTRO_ATENCION, COD_CUIDADOR_PRINCIPAL, COD_NNA,
   //   PROFESIONAL_EVALUACION_PRESELECCION, FECHA_REGISTRO_PRESELECCION, PARENTESCO_CUIDADOR_PRINCIPAL.
   // - Identificación del NNA: apellidos, nombres, SEXO_NNA, FECHA_NACIMIENTO_NNA, EDAD_NNA,
   //   GRUPO_EDAD, tipo y número de documento, país/departamento/provincia/distrito de nacimiento.
   // - Cultura y lengua: IDIOMA_LENGUA_MATERNA_NNA, OTRA_LENGUA_MATERNA, COSTUMBRES_ANTEPASADOS, OTRA_COSTUMBRE.
   // - Discapacidad, seguro y educación: TIENE_DISCAPACIDAD, TIPO_DISCAPACIDAD, GRADO_DISCAPACIDAD,
   //   INSCRIPCION_CONADIS, TIPO_SEGURO, TIPO_EDUCACION, NIVEL_EDUCATIVO, GRADO_INSTRUCCION,
   //   SERVICIO_CUIDADO_DIURNO.
   // - Condición e ingreso: VICTIMA_INDIRECTA_FEMINICIDIO, GESTANTE_NNA, LACTANTE_NNA,
   //   MEDIO_INGRESO_CEDIF, VIA_INGRESO_CEDIF, PERFIL_INGRESO_NNA, AREA_EMOCIONAL,
   //   AREA_SOCIAL_CONDUCTAS, ASPECTO_CONDUCTUAL, APRECIACION_FISICA_OBSERVACION,
   //   ANIO_ANTERIOR_PROMOVIDO, NOMBRE_INSTITUCION_EDUCATIVA.
   // - Anexos y egreso: profesional/fecha de consentimiento, compromiso y autorización de ingreso
   //   (fechas como texto), MOTIVO_EGRESO, FECHA_EGRESO.
   // Los datos se escriben desde la fila NNA_DATOS_START_ROW (base 1).
   private static final String NNA_DATOS_FILE_NAME = "plantilla_nna_datos.xlsx";
   private static final int NNA_DATOS_START_ROW = 4;

   // Evaluación educativa de NNA: el orden del cursor de PRC_CEDIF_EVALUACION_EDUCATIVA_NNA_LISTAR
   // (19 columnas) debe coincidir con las columnas A..S de la plantilla:
   // CENTRO_ATENCION, COD_CUIDADOR_PRINCIPAL, COD_NNA, APELLIDO_PATERNO_NNA, APELLIDO_MATERNO_NNA,
   // NOMBRES_NNA, ANIO_EVALUACION, PERIODO_EVALUACION, FECHA_APLICACION_EVALUACION (texto DD/MM/YYYY),
   // PROFESIONAL_EVALUACION, COM_ORAL_LENGUA_MATERNA, COM_LEE_TEXTOS, COM_ESCRIBE_TEXTOS, COM_TOTAL,
   // COM_NIVEL_LOGRO, MAT_PROBLEMAS_CANTIDAD, MAT_PROBLEMAS_FORMA, MAT_TOTAL, MAT_NIVEL_LOGRO.
   // Los datos se escriben desde la fila NNA_EVALUACION_EDUCATIVA_START_ROW (base 1).
   private static final String NNA_EVALUACION_EDUCATIVA_FILE_NAME = "plantilla_nna_evaluacion_educativa.xlsx";
   private static final int NNA_EVALUACION_EDUCATIVA_START_ROW = 4;

   // Intervención de NNA: el orden del cursor de PRC_CEDIF_INTERVENCION_NNA_LISTAR
   // (15 columnas) debe coincidir con las columnas A..O de la plantilla:
   // CENTRO_ATENCION, COD_CUIDADOR_PRINCIPAL, COD_NNA, APELLIDO_PATERNO_NNA, APELLIDO_MATERNO_NNA,
   // NOMBRES_NNA, AULA, TURNO, PROFESIONAL_INTERVENCION, ANIO_INTERVENCION,
   // FECHA (texto DD/MM/YYYY), INTERVENCION, TALLER, TEMA, ASISTIO ('SI'/'NO').
   // Los datos se escriben desde la fila NNA_INTERVENCION_START_ROW (base 1).
   private static final String NNA_INTERVENCION_FILE_NAME = "plantilla_nna_intervencion.xlsx";
   private static final int NNA_INTERVENCION_START_ROW = 4;

   // Preselección de NNA (evaluación de caracterización): el orden del cursor de
   // PRC_CEDIF_PRESELECCION_NNA_LISTAR (34 columnas) debe coincidir con las columnas A..AH
   // de la plantilla. Agrupado por bloques:
   // - Identificación (8): CENTRO_ATENCION, COD_CUIDADOR_PRINCIPAL, COD_NNA, APELLIDO_PATERNO_NNA,
   //   APELLIDO_MATERNO_NNA, NOMBRES_NNA, PROFESIONAL_EVALUACION, FECHA_REGISTRO_EVALUACION.
   // - Riesgo individual (10): IND_BAJO_RENDIMIENTO .. IND_VIOLENCIA_SEXUAL (prefijo IND_).
   // - Riesgo familiar (12): FAM_ENFERMEDAD_NO_ATENDIDA .. FAM_HACINAMIENTO (prefijo FAM_).
   // - Riesgo del entorno (3): ENT_ENTORNO_RIESGO, ENT_AUSENCIA_SERVICIOS, ENT_SISFOH.
   // - Resultado (1): RESULTADO_GLOBAL.
   // Los datos se escriben desde la fila NNA_PRESELECCION_START_ROW (base 1).
   private static final String NNA_PRESELECCION_FILE_NAME = "plantilla_nna_evaluacion_caracterizacion.xlsx";
   private static final int NNA_PRESELECCION_START_ROW = 4;

   // Cotejo de NNA: el orden del cursor de PRC_CEDIF_COTEJO_NNA_LISTAR (106 columnas) debe
   // coincidir con las columnas A..DB de la plantilla. Agrupado por bloques:
   // - Identificación/evaluación, A..J (10): CENTRO_ATENCION, COD_CUIDADOR_PRINCIPAL (NULL), COD_NNA,
   //   APELLIDO_PATERNO_NNA, APELLIDO_MATERNO_NNA, NOMBRES_NNA, ANIO_EVALUACION (NULL),
   //   PERIODO_EVALUACION, FECHA_APLICACION_COTEJO (texto DD/MM/YYYY), PROFESIONAL_EVALUACION (NULL).
   // - Bloques 1 a 6, K..CD (12 columnas cada uno): Bn_P01..Bn_P10, Bn_PUNTAJE_FINAL,
   //   Bn_CALIFICACION_FINAL. Los bloques de edad no aplicables salen vacíos.
   // - Bloque 7, CE..DA (23 columnas): B7_P01..P07, subtotal (NULL), B7_P08..P14, subtotal (NULL),
   //   B7_P15..P20, subtotal (NULL); DB: EVALUACION_FINAL.
   // Las fechas fechaIni/fechaFin filtran la fecha de aplicación del cotejo, no la de la familia.
   // Los datos se escriben desde la fila NNA_COTEJO_START_ROW (base 1).
   private static final String NNA_COTEJO_FILE_NAME = "plantilla_nna_cotejo.xlsx";
   private static final int NNA_COTEJO_START_ROW = 4;

   // Reevaluación anual de NNA: el orden del cursor de PRC_CEDIF_REEVALUACION_NNA_LISTAR
   // (26 columnas) debe coincidir con las columnas A..Z de la plantilla:
   // CENTRO_ATENCION, COD_CUIDADOR_PRINCIPAL, COD_NNA, APELLIDO_PATERNO_NNA, APELLIDO_MATERNO_NNA,
   // NOMBRES_NNA, ANIO_EVALUACION, PERIODO_EVALUACION, FECHA_APLICACION_REEVALUACION (texto),
   // PROFESIONAL_EVALUACION (NULL), PERFIL_RIESGO_POBREZA, NIVEL_RIESGO_CARACTERIZACION,
   // ASISTENCIA_PUNTUALIDAD_INGRESO, ASISTENCIA_PUNTUALIDAD_SALIDA, PARTICIPACION_FAENAS_LIMPIEZA,
   // PARTICIPACION_REUNIONES_ASAMBLEAS, PARTICIPACION_COMITE_GESTION, PERSISTE_NECESIDAD_SERVICIO,
   // SITUACION_ECONOMICA_MEJORADO, SITUACION_RIESGO_DESPROTECCION, CRISIS_FAMILIAR,
   // PROBLEMAS_SALUD_FAMILIA, CONTINUAR_SEGUN_VISITA, DIFICULTAD_RENDIMIENTO_ESCOLAR,
   // APOYO_PADRES_EDUCATIVO, CONTINUARA_SERVICIO.
   // Las fechas fechaIni/fechaFin filtran PF_FEC_REGISTRA de la familia.
   // Los datos se escriben desde la fila NNA_REEVALUACION_START_ROW (base 1).
   private static final String NNA_REEVALUACION_FILE_NAME = "plantilla_nna_reevaluacion_anual.xlsx";
   private static final int NNA_REEVALUACION_START_ROW = 4;

   // Derivación de NNA: el orden del cursor de PRC_CEDIF_DERIVACION_NNA_LISTAR
   // (12 columnas) debe coincidir con las columnas A..L de la plantilla:
   // CENTRO_ATENCION, COD_CUIDADOR_PRINCIPAL, COD_NNA, APELLIDO_PATERNO_NNA, APELLIDO_MATERNO_NNA,
   // NOMBRES_NNA, NUM_DERIVACIONES (NULL), FECHA_DERIVACION (texto), ENTIDAD_DESTINO_DERIVACION,
   // PERSONA_COORDINO_DERIVACION, CODIGO_AFILIACION_SALUD, MOTIVO_DERIVACION.
   // Las fechas fechaIni/fechaFin filtran PF_FEC_REGISTRA de la familia.
   // Los datos se escriben desde la fila NNA_DERIVACION_START_ROW (base 1).
   private static final String NNA_DERIVACION_FILE_NAME = "plantilla_nna_derivacion.xlsx";
   private static final int NNA_DERIVACION_START_ROW = 4;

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

   @Override
   @Transactional(readOnly = true)
   public byte[] generateFamiliaCompetenciasParentalesExcelReport(LocalDate fechaIni, LocalDate fechaFin,
         Integer idUnidadOrganica) {
      this.validateFilters(fechaIni, fechaFin, idUnidadOrganica);

      List<Map<String, Object>> dataset = this.repository.listFamiliaCompetenciasParentales(fechaIni, fechaFin,
            idUnidadOrganica);

      if (dataset == null || dataset.isEmpty()) {
         throw new NotFoundException();
      }

      return super.excelTemplateReportingService.generateFromTemplate(BASE_PATH,
            COMPETENCIAS_PARENTALES_FILE_NAME,
            ExcelTemplateOptions.startingAtRow(COMPETENCIAS_PARENTALES_START_ROW), dataset);
   }

   @Override
   @Transactional(readOnly = true)
   public byte[] generateNnaDatosExcelReport(LocalDate fechaIni, LocalDate fechaFin, Integer idUnidadOrganica) {
      this.validateFilters(fechaIni, fechaFin, idUnidadOrganica);

      List<Map<String, Object>> dataset = this.repository.listNnaDatos(fechaIni, fechaFin, idUnidadOrganica);

      if (dataset == null || dataset.isEmpty()) {
         throw new NotFoundException();
      }

      return super.excelTemplateReportingService.generateFromTemplate(BASE_PATH, NNA_DATOS_FILE_NAME,
            ExcelTemplateOptions.startingAtRow(NNA_DATOS_START_ROW), dataset);
   }

   @Override
   @Transactional(readOnly = true)
   public byte[] generateNnaEvaluacionEducativaExcelReport(LocalDate fechaIni, LocalDate fechaFin,
         Integer idUnidadOrganica) {
      this.validateFilters(fechaIni, fechaFin, idUnidadOrganica);

      List<Map<String, Object>> dataset = this.repository.listNnaEvaluacionEducativa(fechaIni, fechaFin,
            idUnidadOrganica);

      if (dataset == null || dataset.isEmpty()) {
         throw new NotFoundException();
      }

      return super.excelTemplateReportingService.generateFromTemplate(BASE_PATH,
            NNA_EVALUACION_EDUCATIVA_FILE_NAME,
            ExcelTemplateOptions.startingAtRow(NNA_EVALUACION_EDUCATIVA_START_ROW), dataset);
   }

   @Override
   @Transactional(readOnly = true)
   public byte[] generateNnaIntervencionExcelReport(LocalDate fechaIni, LocalDate fechaFin,
         Integer idUnidadOrganica) {
      this.validateFilters(fechaIni, fechaFin, idUnidadOrganica);

      List<Map<String, Object>> dataset = this.repository.listNnaIntervencion(fechaIni, fechaFin,
            idUnidadOrganica);

      if (dataset == null || dataset.isEmpty()) {
         throw new NotFoundException();
      }

      return super.excelTemplateReportingService.generateFromTemplate(BASE_PATH, NNA_INTERVENCION_FILE_NAME,
            ExcelTemplateOptions.startingAtRow(NNA_INTERVENCION_START_ROW), dataset);
   }

   @Override
   @Transactional(readOnly = true)
   public byte[] generateNnaPreseleccionExcelReport(LocalDate fechaIni, LocalDate fechaFin,
         Integer idUnidadOrganica) {
      this.validateFilters(fechaIni, fechaFin, idUnidadOrganica);

      List<Map<String, Object>> dataset = this.repository.listNnaPreseleccion(fechaIni, fechaFin,
            idUnidadOrganica);

      if (dataset == null || dataset.isEmpty()) {
         throw new NotFoundException();
      }

      return super.excelTemplateReportingService.generateFromTemplate(BASE_PATH, NNA_PRESELECCION_FILE_NAME,
            ExcelTemplateOptions.startingAtRow(NNA_PRESELECCION_START_ROW), dataset);
   }

   @Override
   @Transactional(readOnly = true)
   public byte[] generateNnaCotejoExcelReport(LocalDate fechaIni, LocalDate fechaFin, Integer idUnidadOrganica) {
      // Aquí las fechas filtran la fecha de aplicación del cotejo, no la de la familia
      this.validateFilters(fechaIni, fechaFin, idUnidadOrganica);

      List<Map<String, Object>> dataset = this.repository.listNnaCotejo(fechaIni, fechaFin, idUnidadOrganica);

      if (dataset == null || dataset.isEmpty()) {
         throw new NotFoundException();
      }

      return super.excelTemplateReportingService.generateFromTemplate(BASE_PATH, NNA_COTEJO_FILE_NAME,
            ExcelTemplateOptions.startingAtRow(NNA_COTEJO_START_ROW), dataset);
   }

   @Override
   @Transactional(readOnly = true)
   public byte[] generateNnaReevaluacionExcelReport(LocalDate fechaIni, LocalDate fechaFin,
         Integer idUnidadOrganica) {
      this.validateFilters(fechaIni, fechaFin, idUnidadOrganica);

      List<Map<String, Object>> dataset = this.repository.listNnaReevaluacion(fechaIni, fechaFin,
            idUnidadOrganica);

      if (dataset == null || dataset.isEmpty()) {
         throw new NotFoundException();
      }

      return super.excelTemplateReportingService.generateFromTemplate(BASE_PATH, NNA_REEVALUACION_FILE_NAME,
            ExcelTemplateOptions.startingAtRow(NNA_REEVALUACION_START_ROW), dataset);
   }

   @Override
   @Transactional(readOnly = true)
   public byte[] generateNnaDerivacionExcelReport(LocalDate fechaIni, LocalDate fechaFin,
         Integer idUnidadOrganica) {
      this.validateFilters(fechaIni, fechaFin, idUnidadOrganica);

      List<Map<String, Object>> dataset = this.repository.listNnaDerivacion(fechaIni, fechaFin,
            idUnidadOrganica);

      if (dataset == null || dataset.isEmpty()) {
         throw new NotFoundException();
      }

      return super.excelTemplateReportingService.generateFromTemplate(BASE_PATH, NNA_DERIVACION_FILE_NAME,
            ExcelTemplateOptions.startingAtRow(NNA_DERIVACION_START_ROW), dataset);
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
