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

   public List<Map<String, Object>> listFamiliaCompetenciasParentales(LocalDate fechaIni, LocalDate fechaFin,
         Integer idUnidadOrganica);

   public List<Map<String, Object>> listNnaDatos(LocalDate fechaIni, LocalDate fechaFin,
         Integer idUnidadOrganica);

   public List<Map<String, Object>> listNnaEvaluacionEducativa(LocalDate fechaIni, LocalDate fechaFin,
         Integer idUnidadOrganica);

   public List<Map<String, Object>> listNnaIntervencion(LocalDate fechaIni, LocalDate fechaFin,
         Integer idUnidadOrganica);

   public List<Map<String, Object>> listNnaPreseleccion(LocalDate fechaIni, LocalDate fechaFin,
         Integer idUnidadOrganica);

   public List<Map<String, Object>> listNnaCotejo(LocalDate fechaIni, LocalDate fechaFin,
         Integer idUnidadOrganica);

   public List<Map<String, Object>> listNnaReevaluacion(LocalDate fechaIni, LocalDate fechaFin,
         Integer idUnidadOrganica);

   public List<Map<String, Object>> listNnaDerivacion(LocalDate fechaIni, LocalDate fechaFin,
         Integer idUnidadOrganica);

}
