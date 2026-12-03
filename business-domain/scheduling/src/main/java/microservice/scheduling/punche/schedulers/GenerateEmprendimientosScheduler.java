package microservice.scheduling.punche.schedulers;

import java.io.IOException;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import lombok.AllArgsConstructor;
import microservice.scheduling.punche.domain.GenerateEmprendimientosUseCase;
import microservice.scheduling.punche.properties.EmprendimientosProperties;
import microservice.scheduling.shared.configs.StartupTaskRunner;
import microservice.scheduling.shared.scheduler.BaseScheduler;

@Component
@AllArgsConstructor
@ConditionalOnProperty(value = "schedulers.punche.emprendimientos.report.excel.enabled", havingValue = "true", matchIfMissing = false)
public class GenerateEmprendimientosScheduler extends BaseScheduler implements CommandLineRunner {

   private final GenerateEmprendimientosUseCase useCase;
   private final EmprendimientosProperties properties;
   private final StartupTaskRunner startupTaskRunner;

   @Scheduled(cron = "${schedulers.punche.emprendimientos.report.excel.cron}")
   private void generateEmprendimientosReport() throws IOException {
      super.logInicioTarea(this.properties.getExcel().getFileName());
      this.useCase.generateEmprendimientosReport();
      super.logFinTarea(this.properties.getExcel().getFileName());
   }

   @Override
   public void run(String... args) {
      this.startupTaskRunner.runAsync(this.properties.getExcel().getFileName(), this::generateEmprendimientosReport);
   }

}
