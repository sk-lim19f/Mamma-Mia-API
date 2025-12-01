package test.mammamia.app.config;

import org.mammamia.common.util.UploadFileUtil;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Profile;
import org.springframework.web.multipart.MultipartFile;

@Configuration
@Profile("test")
public class FakeAwsS3UploadFileUtil {

    @Bean
    @Primary
    public UploadFileUtil testUploadFileUtil() {
        return new UploadFileUtil() {
            @Override
            public void upload(String bucketName, String uploadFileName, MultipartFile multipartFile) {

            }

            @Override
            public void delete(String bucketName, String uploadFileName) {

            }
        };
    }
}
