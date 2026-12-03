package microservice.scheduling.punche.schedulers;

import java.io.IOException;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import lombok.AllArgsConstructor;
import lombok.extern.log4j.Log4j2;
import microservice.scheduling.punche.domain.GenerateSeguimientoServicioFamiliaUseCase;
import microservice.scheduling.punche.properties.SeguimientoServicioFamiliaProperties;
import microservice.scheduling.shared.scheduler.BaseScheduler;

@Component
@AllArgsConstructor
@Log4j2
@ConditionalOnProperty(value = "schedulers.punche.seguimiento-servicio-familia.report.excel.enabled", havingValue = "true", matchIfMissing = false)
public class GenerateSeguimientoServicioFamiliaScheduler extends BaseScheduler
      implements CommandLineRunner {

   private final GenerateSeguimientoServicioFamiliaUseCase useCase;
   private final SeguimientoServicioFamiliaProperties properties;

   @Scheduled(cron = "${schedulers.punche.seguimiento-servicio-familia.report.excel.cron}")
   private void generateSeguimientoServicioFamiliaReport() throws IOException {
      super.logInicioTarea(this.properties.getExcel().getFileName());
      this.useCase.generateSeguimientoServicioFamiliaReport();
      super.logFinTarea(this.properties.getExcel().getFileName());
   }

   @Override
   public void run(String... args) {
      // Un fallo en la ejecución inicial no debe abortar el arranque del servicio
      try {
         this.generateSeguimientoServicioFamiliaReport();
      } catch (Exception e) {
         log.error("Error en la ejecución inicial del reporte `{}`: {}",
               this.properties.getExcel().getFileName(), e.getMessage(), e);
      }
   }

}
