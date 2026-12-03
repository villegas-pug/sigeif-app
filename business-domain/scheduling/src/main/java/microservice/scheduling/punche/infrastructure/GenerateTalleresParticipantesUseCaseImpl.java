package microservice.scheduling.punche.infrastructure;

import java.io.IOException;

import org.springframework.stereotype.Service;

import microservice.scheduling.punche.domain.GenerateTalleresParticipantesUseCase;
import microservice.scheduling.punche.properties.TalleresParticipantesProperties;
import microservice.scheduling.shared.repository.BaseRepository;

@Service
public class GenerateTalleresParticipantesUseCaseImpl extends AbstractPuncheRangeReportUseCase
      implements GenerateTalleresParticipantesUseCase {

   public GenerateTalleresParticipantesUseCaseImpl(BaseRepository repository,
         TalleresParticipantesProperties properties) {
      super(repository, properties);
   }

   @Override
   public void generateTalleresParticipantesReport() throws IOException {
      super.generateReport();
   }

   @Override
   protected String getProcedureName() {
      return "PRC_PUNCHE_TALLERES_PARTICIPANTES_LISTAR";
   }

}
