package microservice.scheduling.punche.infrastructure;

import java.io.IOException;

import org.springframework.stereotype.Service;

import microservice.scheduling.punche.domain.GenerateSeguimientoServicioFamiliaUseCase;
import microservice.scheduling.punche.properties.SeguimientoServicioFamiliaProperties;
import microservice.scheduling.shared.repository.BaseRepository;

@Service
public class GenerateSeguimientoServicioFamiliaUseCaseImpl extends AbstractPuncheRangeReportUseCase
      implements GenerateSeguimientoServicioFamiliaUseCase {

   public GenerateSeguimientoServicioFamiliaUseCaseImpl(BaseRepository repository,
         SeguimientoServicioFamiliaProperties properties) {
      super(repository, properties);
   }

   @Override
   public void generateSeguimientoServicioFamiliaReport() throws IOException {
      super.generateReport();
   }

   @Override
   protected String getProcedureName() {
      return "PRC_FAMILIAS_SEGUIMIENTO_LISTAR";
   }

}
