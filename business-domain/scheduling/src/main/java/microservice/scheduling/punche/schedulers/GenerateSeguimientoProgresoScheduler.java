package microservice.scheduling.punche.schedulers;

import java.io.IOException;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import lombok.AllArgsConstructor;
import microservice.scheduling.punche.domain.GenerateSeguimientoProgresoUseCase;
import microservice.scheduling.punche.properties.SeguimientoProgresoProperties;
import microservice.scheduling.shared.configs.StartupTaskRunner;
import microservice.scheduling.shared.scheduler.BaseScheduler;

@Component
@AllArgsConstructor
@ConditionalOnProperty(value = "schedulers.punche.seguimiento-progreso.report.excel.enabled", havingValue = "true", matchIfMissing = false)
public class GenerateSeguimientoProgresoScheduler extends BaseScheduler
      implements CommandLineRunner {

   private final GenerateSeguimientoProgresoUseCase useCase;
   private final SeguimientoProgresoProperties properties;
   private final StartupTaskRunner startupTaskRunner;

   @Scheduled(cron = "${schedulers.punche.seguimiento-progreso.report.excel.cron}")
   private void generateSeguimientoProgresoReport() throws IOException {
      super.logInicioTarea(this.properties.getExcel().getFileName());
      this.useCase.generateSeguimientoProgresoReport();
      super.logFinTarea(this.properties.getExcel().getFileName());
   }

   @Override
   public void run(String... args) {
      this.startupTaskRunner.runAsync(this.properties.getExcel().getFileName(), this::generateSeguimientoProgresoReport);
   }

}
