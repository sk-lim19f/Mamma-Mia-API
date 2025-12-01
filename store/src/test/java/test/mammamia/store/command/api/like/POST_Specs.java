package test.mammamia.store.command.api.like;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mammamia.store.command.api.dto.ApplyStoreLikeRequest;
import org.mammamia.store.command.domain.repository.StoreLikeRepository;
import org.mammamia.store.command.domain.type.StoreStatus;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.test.context.ActiveProfiles;
import test.mammamia.app.AppTest;
import test.mammamia.test.factory.MemberFactory;
import test.mammamia.test.factory.StoreFactory;
import test.mammamia.test.factory.TokenFactory;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

@AppTest
@ActiveProfiles("test")
@DisplayName("POST /api/v1/store/like")
@SuppressWarnings("NonAsciiCharacters")
public class POST_Specs {

    @Autowired
    private TestRestTemplate client;

    @Autowired
    private MemberFactory memberFactory;

    @Autowired
    private StoreFactory storeFactory;

    @Autowired
    private TokenFactory tokenFactory;

    @Autowired
    private StoreLikeRepository storeLikeRepository;


    private Long memberId;
    private Long mammaMiaStoreId;
    private Long challengeStoreId;
    private String accessToken;

    @BeforeEach
    void setUp() {
        memberId = memberFactory.get().getId();
        accessToken = tokenFactory.get(memberId).accessToken();
        mammaMiaStoreId = storeFactory.get(StoreStatus.NORMAL).getId();
        challengeStoreId = storeFactory.get(StoreStatus.CHALLENGE).getId();
    }

    @Test
    void 로그인이_되어있지_않을경우_401_Unauthorized_상태코드를_반환한다() {
        // Arrange
        var request = new ApplyStoreLikeRequest(
            mammaMiaStoreId
        );

        // Act
        var response = client.postForEntity(
            "/api/v1/store/like",
            request,
            void.class
        );

        // Assert
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.UNAUTHORIZED);
    }

    @Test
    void 사용자가_맘마미아를_누른_적_없는_맘마_픽일_경우_정상적으로_저장된다() {
        // Arrange
        var body = new ApplyStoreLikeRequest(
            mammaMiaStoreId
        );

        var header = new HttpHeaders();
        header.setBearerAuth(accessToken);

        var request = new HttpEntity<>(
            body,
            header
        );

        // Act
        var response = client.postForEntity(
            "/api/v1/store/like",
            request,
            void.class
        );

        // Assert
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(storeLikeRepository.findByMemberId(memberId))
            .hasValueSatisfying(it ->
                assertThat(it.getLikeType()).isEqualTo(StoreStatus.NORMAL.getLikeType())
            );
    }

    @Test
    void 사용자가_치얼업을_누른_적_없는_도전_맛집일_경우_정상적으로_저장된다() {
        // Arrange
        var body = new ApplyStoreLikeRequest(
            challengeStoreId
        );

        var header = new HttpHeaders();
        header.setBearerAuth(accessToken);

        var request = new HttpEntity<>(
            body,
            header
        );

        // Act
        var response = client.postForEntity(
            "/api/v1/store/like",
            request,
            void.class
        );

        // Assert
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(storeLikeRepository.findByMemberId(memberId))
            .hasValueSatisfying(it ->
                assertThat(it.getLikeType()).isEqualTo(StoreStatus.CHALLENGE.getLikeType())
            );
    }

    @Test
    void 사용자가_맘마미아를_누른_적_있는_맘마_픽일_경우_400_Bad_Request_상태코드를_반환한다() {
        // Arrange
        var body = new ApplyStoreLikeRequest(
            mammaMiaStoreId
        );

        var header = new HttpHeaders();
        header.setBearerAuth(accessToken);

        var request = new HttpEntity<>(
            body,
            header
        );

        client.postForEntity(
            "/api/v1/store/like",
            request,
            void.class
        );

        // Act
        var response = client.postForEntity(
            "/api/v1/store/like",
            request,
            void.class
        );

        // Assert
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST);
    }

    @Test
    void 사용자가_치얼업을_누른_적_있는_도전_맛집일_경우_400_Bad_Request_상태코드를_반환한다() {
        // Arrange
        var body = new ApplyStoreLikeRequest(
            challengeStoreId
        );

        var header = new HttpHeaders();
        header.setBearerAuth(accessToken);

        var request = new HttpEntity<>(
            body,
            header
        );

        client.postForEntity(
            "/api/v1/store/like",
            request,
            void.class
        );

        // Act
        var response = client.postForEntity(
            "/api/v1/store/like",
            request,
            void.class
        );

        // Assert
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST);
    }

    @Test
    void 존재하지_않는_가게에_좋아요를_누를_경우_404_Not_Found_상태코드를_반환한다() {
        // Arrange
        var body = new ApplyStoreLikeRequest(
            10000L
        );

        var header = new HttpHeaders();
        header.setBearerAuth(accessToken);

        var request = new HttpEntity<>(
            body,
            header
        );

        // Act
        var response = client.postForEntity(
            "/api/v1/store/like",
            request,
            void.class
        );

        // Assert
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);
    }
}
