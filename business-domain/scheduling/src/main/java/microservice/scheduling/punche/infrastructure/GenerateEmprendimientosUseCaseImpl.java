package microservice.scheduling.punche.infrastructure;

import java.io.IOException;

import org.springframework.stereotype.Service;

import microservice.scheduling.punche.domain.GenerateEmprendimientosUseCase;
import microservice.scheduling.punche.properties.EmprendimientosProperties;
import microservice.scheduling.shared.repository.BaseRepository;

@Service
public class GenerateEmprendimientosUseCaseImpl extends AbstractPuncheRangeReportUseCase
      implements GenerateEmprendimientosUseCase {

   public GenerateEmprendimientosUseCaseImpl(BaseRepository repository,
         EmprendimientosProperties properties) {
      super(repository, properties);
   }

   @Override
   public void generateEmprendimientosReport() throws IOException {
      super.generateReport();
   }

   @Override
   protected String getProcedureName() {
      return "PRC_EMPRENDIMIENTOS_LISTAR";
   }

}
