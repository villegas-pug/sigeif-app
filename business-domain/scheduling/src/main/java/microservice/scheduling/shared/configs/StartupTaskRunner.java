package microservice.scheduling.shared.configs;

import java.util.concurrent.Executor;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

import lombok.extern.log4j.Log4j2;

/**
 * Ejecuta tareas de arranque en el executor `startupTaskExecutor` para no
 * bloquear el hilo principal. Un fallo en la tarea se registra y no se propaga.
 */
@Component
@Log4j2
public class StartupTaskRunner {

   private final Executor executor;

   public StartupTaskRunner(@Qualifier("startupTaskExecutor") Executor executor) {
      this.executor = executor;
   }

   @FunctionalInterface
   public interface StartupTask {
      void run() throws Exception;
   }

   public void runAsync(String taskName, StartupTask task) {
      this.executor.execute(() -> {
         try {
            task.run();
         } catch (Exception e) {
            log.error("Error en la ejecución inicial de la tarea `{}`: {}", taskName, e.getMessage(), e);
         }
      });
   }

}
