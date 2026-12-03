package microservice.scheduling.punche.infrastructure;

import java.io.IOException;

import org.springframework.stereotype.Service;

import microservice.scheduling.punche.domain.GeneratePatfamUseCase;
import microservice.scheduling.punche.properties.PatfamProperties;
import microservice.scheduling.shared.repository.BaseRepository;

@Service
public class GeneratePatfamUseCaseImpl extends AbstractPuncheRangeReportUseCase
      implements GeneratePatfamUseCase {

   public GeneratePatfamUseCaseImpl(BaseRepository repository, PatfamProperties properties) {
      super(repository, properties);
   }

   @Override
   public void generatePatfamReport() throws IOException {
      super.generateReport();
   }

   @Override
   protected String getProcedureName() {
      return "PRC_PUNCHE_PATFAM_LISTAR";
   }

}
