package microservice.punche.programaciontallerfamilia.dtos;

import java.time.LocalDateTime;

public record ProgramacionTallerFamiliaResumenResponse(
      Long idProgTaller, Long idProgTallFam, String nombreTaller, String tema, String lugarTaller,
      LocalDateTime fecHoraIni, LocalDateTime fecHoraFin, Integer estado, Integer asistio) {}
