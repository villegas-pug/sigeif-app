package microservice.scheduling.punche.infrastructure;

import java.io.IOException;

import org.springframework.stereotype.Service;

import microservice.scheduling.punche.domain.GenerateSeguimientoProgresoUseCase;
import microservice.scheduling.punche.properties.SeguimientoProgresoProperties;
import microservice.scheduling.shared.repository.BaseRepository;

@Service
public class GenerateSeguimientoProgresoUseCaseImpl extends AbstractPuncheRangeReportUseCase
      implements GenerateSeguimientoProgresoUseCase {

   public GenerateSeguimientoProgresoUseCaseImpl(BaseRepository repository,
         SeguimientoProgresoProperties properties) {
      super(repository, properties);
   }

   @Override
   public void generateSeguimientoProgresoReport() throws IOException {
      super.generateReport();
   }

   @Override
   protected String getProcedureName() {
      return "PRC_PUNCHE_SEGUIMIENTO_PROGRESO_LISTAR";
   }

}
