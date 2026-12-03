package microservice.scheduling.punche.properties;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;
import org.springframework.validation.annotation.Validated;

@Validated
@Component
@ConfigurationProperties(prefix = "schedulers.punche.emprendimientos.report")
public class EmprendimientosProperties extends PuncheRangeReportProperties {
}
