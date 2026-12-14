package microservice.cedif.domain.ports.in.reporting;

import java.time.LocalDate;

public interface FamiliaReportingServicePort {

   public byte[] generateFichaFamiliaExcelReport(LocalDate fechaIni, LocalDate fechaFin, Integer idUnidadOrganica);

}
