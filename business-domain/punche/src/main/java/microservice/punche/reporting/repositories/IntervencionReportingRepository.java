package microservice.punche.reporting.repositories;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

public interface IntervencionReportingRepository {

    List<Map<String, Object>> executeSesionesListar(LocalDate fechaIni, LocalDate fechaFin, Long idZona);

    List<Map<String, Object>> executeTalleresFamiliasListar(LocalDate fechaIni, LocalDate fechaFin, Long idZona);

    List<Map<String, Object>> executePatfamListar(LocalDate fechaIni, LocalDate fechaFin, Long idZona);

    List<Map<String, Object>> executeTalleresParticipantesListar(LocalDate fechaIni, LocalDate fechaFin, Long idZona);

}
