package microservice.punche.programaciontallerfamilia.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import microservice.punche.programaciontallerfamilia.dtos.ProgramacionTallerFamiliaResumenResponse;
import microservice.shared_data.entities.ProgramacionTallerFamiliaEntity;

public interface ProgramacionTallerFamiliaJpaRepositiry extends JpaRepository<ProgramacionTallerFamiliaEntity, Long> {

      @Query("""
                  SELECT new microservice.punche.programaciontallerfamilia.dtos.ProgramacionTallerFamiliaResumenResponse(
                      pt.idProgTaller, ptf.idProgTallFam, t.descripcion, pt.tema, pt.lugarTaller,
                      pt.fecHoraIni, pt.fecHoraFin, pt.estado, ptf.asistio)
                  FROM ProgramacionTallerFamiliaEntity ptf
                  JOIN ptf.progTaller pt
                  JOIN pt.taller t
                  WHERE ptf.familia.idFamilia = :idFamilia
                    AND t.idTaller = :idTaller
                    AND pt.eliminado = 0 AND pt.estado = 1
                    AND ptf.eliminado = 0 AND ptf.estado = 1
                  ORDER BY pt.fecHoraIni DESC, ptf.idProgTallFam DESC
                  """)
      List<ProgramacionTallerFamiliaResumenResponse> findResumenByFamiliaAndTaller(
                  @Param("idFamilia") Long idFamilia, @Param("idTaller") Integer idTaller);

}
