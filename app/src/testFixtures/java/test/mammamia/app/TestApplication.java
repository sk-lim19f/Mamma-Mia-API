package test.mammamia.app;

import org.mammamia.common.config.S3Property;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication(scanBasePackages = {
    "org.mammamia",
    "test.mammamia"
})
@EnableFeignClients(basePackages = "org.mammamia")
@EnableJpaRepositories(basePackages = "org.mammamia")
@EntityScan(basePackages = "org.mammamia")
@EnableConfigurationProperties(S3Property.class)
public class TestApplication {
}
