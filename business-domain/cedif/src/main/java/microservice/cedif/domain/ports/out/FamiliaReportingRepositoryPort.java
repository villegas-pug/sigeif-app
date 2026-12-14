package microservice.cedif.domain.ports.out;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

public interface FamiliaReportingRepositoryPort {

   public List<Map<String, Object>> listFichaFamilia(LocalDate fechaIni, LocalDate fechaFin,
         Integer idUnidadOrganica);

}
