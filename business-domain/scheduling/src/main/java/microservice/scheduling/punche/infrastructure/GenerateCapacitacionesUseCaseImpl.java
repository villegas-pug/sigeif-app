package microservice.scheduling.punche.infrastructure;

import java.io.IOException;

import org.springframework.stereotype.Service;

import microservice.scheduling.punche.domain.GenerateCapacitacionesUseCase;
import microservice.scheduling.punche.properties.CapacitacionesProperties;
import microservice.scheduling.shared.repository.BaseRepository;

@Service
public class GenerateCapacitacionesUseCaseImpl extends AbstractPuncheRangeReportUseCase
      implements GenerateCapacitacionesUseCase {

   public GenerateCapacitacionesUseCaseImpl(BaseRepository repository,
         CapacitacionesProperties properties) {
      super(repository, properties);
   }

   @Override
   public void generateCapacitacionesReport() throws IOException {
      super.generateReport();
   }

   @Override
   protected String getProcedureName() {
      return "PRC_PUNCHE_CAPACITACIONES_FAMILIAS_LISTAR";
   }

}
