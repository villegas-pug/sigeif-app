package microservice.scheduling.punche.schedulers;

import java.io.IOException;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import lombok.AllArgsConstructor;
import microservice.scheduling.punche.domain.GenerateCapacitacionesUseCase;
import microservice.scheduling.punche.properties.CapacitacionesProperties;
import microservice.scheduling.shared.configs.StartupTaskRunner;
import microservice.scheduling.shared.scheduler.BaseScheduler;

@Component
@AllArgsConstructor
@ConditionalOnProperty(value = "schedulers.punche.capacitaciones.report.excel.enabled", havingValue = "true", matchIfMissing = false)
public class GenerateCapacitacionesScheduler extends BaseScheduler implements CommandLineRunner {

   private final GenerateCapacitacionesUseCase useCase;
   private final CapacitacionesProperties properties;
   private final StartupTaskRunner startupTaskRunner;

   @Scheduled(cron = "${schedulers.punche.capacitaciones.report.excel.cron}")
   private void generateCapacitacionesReport() throws IOException {
      super.logInicioTarea(this.properties.getExcel().getFileName());
      this.useCase.generateCapacitacionesReport();
      super.logFinTarea(this.properties.getExcel().getFileName());
   }

   @Override
   public void run(String... args) {
      this.startupTaskRunner.runAsync(this.properties.getExcel().getFileName(), this::generateCapacitacionesReport);
   }

}
