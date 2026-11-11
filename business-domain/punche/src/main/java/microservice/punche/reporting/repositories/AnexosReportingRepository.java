package microservice.punche.reporting.repositories;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

public interface AnexosReportingRepository {

    List<Map<String, Object>> executeCapacitacionesFamiliasListar(LocalDate fechaIni, LocalDate fechaFin, Long idZona);

    List<Map<String, Object>> executeEmprendimientosListar(LocalDate fechaIni, LocalDate fechaFin, Long idZona);

    List<Map<String, Object>> executeConductasRiesgoListar(LocalDate fechaIni, LocalDate fechaFin, Long idZona);

    List<Map<String, Object>> executeFamiliasSeguimientoListar(LocalDate fechaIni, LocalDate fechaFin, Long idZona);

    List<Map<String, Object>> executePuncheSatisfListar(LocalDate fechaIni, LocalDate fechaFin, Long idZona);

    List<Map<String, Object>> executeReferenciaDerivacionListar(LocalDate fechaIni, LocalDate fechaFin, Long idZona);

    List<Map<String, Object>> executeComposicionFamiliarListar(LocalDate fechaIni, LocalDate fechaFin, Long idZona);

    List<Map<String, Object>> executeSeguimientoProgresoListar(LocalDate fechaIni, LocalDate fechaFin, Long idZona);

    List<Map<String, Object>> executeFamiliasPrecalifListar(LocalDate fechaIni, LocalDate fechaFin, Long idZona);

    List<Map<String, Object>> executePuncheFfsilListar(LocalDate fechaIni, LocalDate fechaFin, Long idZona);

    List<Map<String, Object>> executeIdentFamiliarListar(LocalDate fechaIni, LocalDate fechaFin, Long idZona);

    List<Map<String, Object>> executeDiagnosticoFamiliarListar(LocalDate fechaIni, LocalDate fechaFin, Long idZona);

    List<Map<String, Object>> executeTsvListar(LocalDate fechaIni, LocalDate fechaFin, Long idZona);

    List<Map<String, Object>> executePuncheCrianzaListar(LocalDate fechaIni, LocalDate fechaFin, Long idZona);

}
