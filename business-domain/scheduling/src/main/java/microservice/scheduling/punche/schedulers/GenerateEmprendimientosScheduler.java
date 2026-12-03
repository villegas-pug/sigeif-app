package microservice.scheduling.punche.schedulers;

import java.io.IOException;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import lombok.AllArgsConstructor;
import lombok.extern.log4j.Log4j2;
import microservice.scheduling.punche.domain.GenerateEmprendimientosUseCase;
import microservice.scheduling.punche.properties.EmprendimientosProperties;
import microservice.scheduling.shared.scheduler.BaseScheduler;

@Component
@AllArgsConstructor
@Log4j2
@ConditionalOnProperty(value = "schedulers.punche.emprendimientos.report.excel.enabled", havingValue = "true", matchIfMissing = false)
public class GenerateEmprendimientosScheduler extends BaseScheduler implements CommandLineRunner {

   private final GenerateEmprendimientosUseCase useCase;
   private final EmprendimientosProperties properties;

   @Scheduled(cron = "${schedulers.punche.emprendimientos.report.excel.cron}")
   private void generateEmprendimientosReport() throws IOException {
      super.logInicioTarea(this.properties.getExcel().getFileName());
      this.useCase.generateEmprendimientosReport();
      super.logFinTarea(this.properties.getExcel().getFileName());
   }

   @Override
   public void run(String... args) {
      // Un fallo en la ejecución inicial no debe abortar el arranque del servicio
      try {
         this.generateEmprendimientosReport();
      } catch (Exception e) {
         log.error("Error en la ejecución inicial del reporte `{}`: {}",
               this.properties.getExcel().getFileName(), e.getMessage(), e);
      }
   }

}
