package microservice.scheduling.punche.schedulers;

import java.io.IOException;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import lombok.AllArgsConstructor;
import microservice.scheduling.punche.domain.GenerateSeguimientoServicioFamiliaUseCase;
import microservice.scheduling.punche.properties.SeguimientoServicioFamiliaProperties;
import microservice.scheduling.shared.configs.StartupTaskRunner;
import microservice.scheduling.shared.scheduler.BaseScheduler;

@Component
@AllArgsConstructor
@ConditionalOnProperty(value = "schedulers.punche.seguimiento-servicio-familia.report.excel.enabled", havingValue = "true", matchIfMissing = false)
public class GenerateSeguimientoServicioFamiliaScheduler extends BaseScheduler
      implements CommandLineRunner {

   private final GenerateSeguimientoServicioFamiliaUseCase useCase;
   private final SeguimientoServicioFamiliaProperties properties;
   private final StartupTaskRunner startupTaskRunner;

   @Scheduled(cron = "${schedulers.punche.seguimiento-servicio-familia.report.excel.cron}")
   private void generateSeguimientoServicioFamiliaReport() throws IOException {
      super.logInicioTarea(this.properties.getExcel().getFileName());
      this.useCase.generateSeguimientoServicioFamiliaReport();
      super.logFinTarea(this.properties.getExcel().getFileName());
   }

   @Override
   public void run(String... args) {
      this.startupTaskRunner.runAsync(this.properties.getExcel().getFileName(), this::generateSeguimientoServicioFamiliaReport);
   }

}
