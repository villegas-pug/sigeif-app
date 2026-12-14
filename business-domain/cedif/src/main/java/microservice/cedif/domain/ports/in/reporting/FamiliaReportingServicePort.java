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

}
