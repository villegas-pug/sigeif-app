package microservice.cedif.domain.ports.out;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

public interface FamiliaReportingRepositoryPort {

   public List<Map<String, Object>> listFichaFamilia(LocalDate fechaIni, LocalDate fechaFin,
         Integer idUnidadOrganica);

   public List<Map<String, Object>> listFamiliaTallerOcupacional(LocalDate fechaIni, LocalDate fechaFin,
         Integer idUnidadOrganica);

   public List<Map<String, Object>> listFamiliaConsejeria(LocalDate fechaIni, LocalDate fechaFin,
         Integer idUnidadOrganica);

   public List<Map<String, Object>> listFamiliaPatfamSesiones(LocalDate fechaIni, LocalDate fechaFin,
         Integer idUnidadOrganica);

   public List<Map<String, Object>> listFamiliaIntervencion(LocalDate fechaIni, LocalDate fechaFin,
         Integer idUnidadOrganica);

}
