package microservice.scheduling.punche.schedulers;

import java.io.IOException;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import lombok.AllArgsConstructor;
import microservice.scheduling.punche.domain.GenerateTalleresParticipantesUseCase;
import microservice.scheduling.punche.properties.TalleresParticipantesProperties;
import microservice.scheduling.shared.configs.StartupTaskRunner;
import microservice.scheduling.shared.scheduler.BaseScheduler;

@Component
@AllArgsConstructor
@ConditionalOnProperty(value = "schedulers.punche.talleres-participantes.report.excel.enabled", havingValue = "true", matchIfMissing = false)
public class GenerateTalleresParticipantesScheduler extends BaseScheduler implements CommandLineRunner {

   private final GenerateTalleresParticipantesUseCase useCase;
   private final TalleresParticipantesProperties properties;
   private final StartupTaskRunner startupTaskRunner;

   @Scheduled(cron = "${schedulers.punche.talleres-participantes.report.excel.cron}")
   private void generateTalleresParticipantesReport() throws IOException {
      super.logInicioTarea(this.properties.getExcel().getFileName());
      this.useCase.generateTalleresParticipantesReport();
      super.logFinTarea(this.properties.getExcel().getFileName());
   }

   @Override
   public void run(String... args) {
      this.startupTaskRunner.runAsync(this.properties.getExcel().getFileName(), this::generateTalleresParticipantesReport);
   }

}
