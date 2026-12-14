package microservice.cedif.domain.ports.in.reporting;

import java.time.LocalDate;

public interface FamiliaReportingServicePort {

   public byte[] generateFichaFamiliaExcelReport(LocalDate fechaIni, LocalDate fechaFin, Integer idUnidadOrganica);

   public byte[] generateFamiliaTallerOcupacionalExcelReport(LocalDate fechaIni, LocalDate fechaFin,
         Integer idUnidadOrganica);

   public byte[] generateFamiliaConsejeriaExcelReport(LocalDate fechaIni, LocalDate fechaFin,
         Integer idUnidadOrganica);

   public byte[] generateFamiliaPlanAccionExcelReport(LocalDate fechaIni, LocalDate fechaFin,
         Integer idUnidadOrganica);

   public byte[] generateFamiliaIntervencionExcelReport(LocalDate fechaIni, LocalDate fechaFin,
         Integer idUnidadOrganica);

   public byte[] generateFamiliaCompetenciasParentalesExcelReport(LocalDate fechaIni, LocalDate fechaFin,
         Integer idUnidadOrganica);

   public byte[] generateNnaDatosExcelReport(LocalDate fechaIni, LocalDate fechaFin, Integer idUnidadOrganica);

   public byte[] generateNnaEvaluacionEducativaExcelReport(LocalDate fechaIni, LocalDate fechaFin,
         Integer idUnidadOrganica);

   public byte[] generateNnaIntervencionExcelReport(LocalDate fechaIni, LocalDate fechaFin,
         Integer idUnidadOrganica);

   public byte[] generateNnaPreseleccionExcelReport(LocalDate fechaIni, LocalDate fechaFin,
         Integer idUnidadOrganica);

   public byte[] generateNnaCotejoExcelReport(LocalDate fechaIni, LocalDate fechaFin, Integer idUnidadOrganica);

   public byte[] generateNnaReevaluacionExcelReport(LocalDate fechaIni, LocalDate fechaFin,
         Integer idUnidadOrganica);

   public byte[] generateNnaDerivacionExcelReport(LocalDate fechaIni, LocalDate fechaFin,
         Integer idUnidadOrganica);

}
