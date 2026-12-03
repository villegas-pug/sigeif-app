package microservice.scheduling.punche.infrastructure;

import java.io.IOException;

import org.springframework.stereotype.Service;

import microservice.scheduling.punche.domain.GenerateReferenciaDerivacionUseCase;
import microservice.scheduling.punche.properties.ReferenciaDerivacionProperties;
import microservice.scheduling.shared.repository.BaseRepository;

@Service
public class GenerateReferenciaDerivacionUseCaseImpl extends AbstractPuncheRangeReportUseCase
      implements GenerateReferenciaDerivacionUseCase {

   public GenerateReferenciaDerivacionUseCaseImpl(BaseRepository repository,
         ReferenciaDerivacionProperties properties) {
      super(repository, properties);
   }

   @Override
   public void generateReferenciaDerivacionReport() throws IOException {
      super.generateReport();
   }

   @Override
   protected String getProcedureName() {
      return "PRC_PUNCHE_REFERENCIA_DERIVACION_LISTAR";
   }

}
