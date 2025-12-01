package test.mammamia.app.config;

import org.springframework.boot.test.web.client.TestRestTemplate;

public record TestFixture(TestRestTemplate client) {
}
