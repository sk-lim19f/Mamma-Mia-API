package test.mammamia.test.fixture;

import org.springframework.core.io.ClassPathResource;
import org.springframework.mock.web.MockMultipartFile;

import java.io.IOException;

public class ImageFixture {

    public static MockMultipartFile get() throws IOException {
        return new MockMultipartFile(
            "files",
            "sample.png",
            "image/png",
            new ClassPathResource("sample.jpg").getInputStream()
        );
    }
}
