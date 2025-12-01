package test.mammamia.test.factory;

import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.stereotype.Component;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import test.mammamia.test.fixture.ImageFixture;

import java.io.IOException;
import java.util.List;
import java.util.stream.Stream;

import static java.util.Objects.requireNonNull;

@Component
@RequiredArgsConstructor
public class UtilFactory {

    private final ObjectMapper objectMapper;

    public MockMultipartFile getImage() throws IOException {
        return ImageFixture.get();
    }

    public MultiValueMap<String, Object> createMultipartBody(
        String jsonPartName,
        Object jsonObject,
        String filePartName,
        List<MockMultipartFile> files
    ) {
        try {
            MultiValueMap<String, Object> multiValueMap = new LinkedMultiValueMap<>();

            String json = objectMapper.writeValueAsString(jsonObject);
            multiValueMap.add(jsonPartName, new HttpEntity<>(json, createJsonHeader()));

            Stream.ofNullable(files)
                .flatMap(List::stream)
                .map(file -> toFilePart(file, filePartName))
                .forEach(entity -> multiValueMap.add(filePartName, entity));

            return multiValueMap;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public MultiValueMap<String, Object> createMultipartBody(
        String jsonPartName,
        Object jsonObject,
        String filePartName1,
        List<MockMultipartFile> file1,
        String filePartName2,
        List<MockMultipartFile> file2
    ) {
        try {
            MultiValueMap<String, Object> multiValueMap = new LinkedMultiValueMap<>();

            String json = objectMapper.writeValueAsString(jsonObject);
            multiValueMap.add(jsonPartName, new HttpEntity<>(json, createJsonHeader()));

            Stream.ofNullable(file1)
                .flatMap(List::stream)
                .map(file -> toFilePart(file, filePartName1))
                .forEach(entity -> multiValueMap.add(filePartName1, entity));

            Stream.ofNullable(file2)
                .flatMap(List::stream)
                .map(file -> toFilePart(file, filePartName2))
                .forEach(entity -> multiValueMap.add(filePartName2, entity));

            return multiValueMap;

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private static HttpEntity<byte[]> toFilePart(MockMultipartFile file, String filePartName) {
        try {
            return new HttpEntity<>(file.getBytes(), createFileHeader(file, filePartName));
        } catch (IOException e) {
            throw new RuntimeException("Failed to read file: " + filePartName, e);
        }
    }

    private static HttpHeaders createJsonHeader() {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        return headers;
    }

    private static HttpHeaders createFileHeader(MockMultipartFile file, String filePartName) {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.parseMediaType(requireNonNull(file.getContentType())));
        headers.setContentDispositionFormData(filePartName, file.getOriginalFilename());
        return headers;
    }
}
