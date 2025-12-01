package test.mammamia.app;


import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import test.mammamia.app.config.FakeAwsS3UploadFileUtil;
import test.mammamia.app.config.FakeTokenConfig;
import test.mammamia.app.config.TestFixtureConfiguration;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@SpringBootTest(
    classes = {
        TestApplication.class,
        TestFixtureConfiguration.class,
        FakeTokenConfig.class,
        FakeAwsS3UploadFileUtil.class
    },
    webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT
)
@ExtendWith(SpringExtension.class)
public @interface AppTest {
}
