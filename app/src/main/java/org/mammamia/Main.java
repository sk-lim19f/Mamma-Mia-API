package org.mammamia;

import org.mammamia.common.config.S3Property;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.cloud.openfeign.EnableFeignClients;

@EnableConfigurationProperties(S3Property.class)
@SpringBootApplication(scanBasePackages = "org.mammamia")
@EnableFeignClients(basePackages = "org.mammamia")
public class Main {
    public static void main(String[] args) {
        SpringApplication.run(Main.class, args);
    }
}
