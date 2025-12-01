package test.mammamia.store.command.api.challengeStore;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mammamia.store.command.api.dto.RegisterChallengeStoreResponse;
import org.mammamia.store.command.domain.type.ChallengeStoreApplicationStatus;
import org.mammamia.store.query.domain.entity.ReadOnlyChallengeApplicationStore;
import org.mammamia.store.query.domain.repository.ReadOnlyChallengeApplicationStoreRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.test.context.ActiveProfiles;
import test.mammamia.app.AppTest;
import test.mammamia.test.factory.*;

import java.io.IOException;
import java.util.List;

import static java.util.Objects.requireNonNull;
import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

@AppTest
@ActiveProfiles("test")
@DisplayName("POST  /api/v1/store/challenge-application")
@SuppressWarnings("NonAsciiCharacters")
public class POST_Specs {

    @Autowired
    private TestRestTemplate client;

    @Autowired
    private MemberFactory memberFactory;

    @Autowired
    private TokenFactory tokenFactory;

    @Autowired
    private StationFactory stationFactory;

    @Autowired
    private ChallengeStoreFactory challengeStoreFactory;

    @Autowired
    private UtilFactory utilFactory;

    @Autowired
    private ReadOnlyChallengeApplicationStoreRepository readOnlyChallengeApplicationStoreRepository;

    private Long memberId;
    private String accessToken;
    private MockMultipartFile storeImage;
    private MockMultipartFile menuImage;

    @BeforeEach
    void setUp() throws IOException {
        memberId = memberFactory.get().getId();
        accessToken = tokenFactory.get(memberId).accessToken();
        storeImage = utilFactory.getImage();
        menuImage = utilFactory.getImage();
    }

    @Test
    void 로그인이_되어있지_않을경우_401_Unauthorized_상태코드를_반환한다() {
        // Arrange
        var request = challengeStoreFactory.getRequest();

        // Act
        var response = client.postForEntity(
            "/api/v1/store/challenge-application",
            request,
            RegisterChallengeStoreResponse.class
        );

        // Assert
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.UNAUTHORIZED);
    }

    @Test
    void 도전맛집이_정상적으로_등록되면_해당_가게_ID를_반환하며_200_OK_상태코드를_응답한다() {
        // Arrange
        var body = challengeStoreFactory.getRequest();

        var multipartBody = utilFactory.createMultipartBody(
            "request",
            body,
            "storeImages",
            List.of(storeImage),
            "menuImages",
            List.of(menuImage)
        );

        var header = new HttpHeaders();
        header.setBearerAuth(accessToken);
        header.setContentType(MediaType.MULTIPART_FORM_DATA);

        var request = new HttpEntity<>(
            multipartBody,
            header
        );

        // Act
        var response = client.postForEntity(
            "/api/v1/store/challenge-application",
            request,
            RegisterChallengeStoreResponse.class
        );

        // Assert
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isNotNull();
    }

    @Test
    void 도전맛집이_정상적으로_등록되면_검수_상태는_검수중_상태로_저장된다() {
        // Arrange
        var body = challengeStoreFactory.getRequest();

        var multipartBody = utilFactory.createMultipartBody(
            "request",
            body,
            "storeImages",
            List.of(storeImage),
            "menuImages",
            List.of(menuImage)
        );

        var header = new HttpHeaders();
        header.setBearerAuth(accessToken);
        header.setContentType(MediaType.MULTIPART_FORM_DATA);

        var request = new HttpEntity<>(
            multipartBody,
            header
        );

        // Act
        var response = client.postForEntity(
            "/api/v1/store/challenge-application",
            request,
            RegisterChallengeStoreResponse.class
        );

        // Assert
        ReadOnlyChallengeApplicationStore store = readOnlyChallengeApplicationStoreRepository
            .findByIdAndMemberId(
                requireNonNull(response.getBody()).reviewStoreId(),
                memberId
            ).orElseThrow();

        assertThat(store.getLatestApplicationStatus())
            .isEqualTo(ChallengeStoreApplicationStatus.PENDING.getCode());
    }
}
