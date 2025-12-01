package test.mammamia.store.command.api.bookmark;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mammamia.store.command.domain.repository.StoreBookmarkRepository;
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
@DisplayName("POST /api/v1/store/{id}/bookmark")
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
    private StoreBookmarkRepository storeBookmarkRepository;


    private Long memberId;
    private Long storeId;
    private String accessToken;

    @BeforeEach
    void setUp() {
        memberId = memberFactory.get().getId();
        accessToken = tokenFactory.get(memberId).accessToken();
        storeId = storeFactory.get(StoreStatus.NORMAL).getId();
    }

    @Test
    void 로그인이_되어있지_않을경우_401_Unauthorized_상태코드를_반환한다() {
        // Arrange & Act
        var response = client.postForEntity(
            "/api/v1/store/{id}/bookmark",
            null,
            Void.class,
            storeId
        );

        // Assert
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.UNAUTHORIZED);
    }

    @Test
    void 사용자가_북마크를_누른_적_없는_가게일_경우_정상적으로_저장된다() {
        // Arrange
        var header = new HttpHeaders();
        header.setBearerAuth(accessToken);

        var request = new HttpEntity<>(
            null,
            header
        );

        // Act
        var response = client.postForEntity(
            "/api/v1/store/{id}/bookmark",
            request,
            Void.class,
            storeId
        );

        // Assert
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(storeBookmarkRepository.existsByMemberIdAndStoreId(memberId, storeId)).isTrue();
    }

    @Test
    void 사용자가_북마크를_누른_적_있는_가게에_중복으로_북마크를_추가할_경우_400_Bad_Request_상태코드를_응답한다() {
        // Arrange
        var header = new HttpHeaders();
        header.setBearerAuth(accessToken);

        var request = new HttpEntity<>(
            null,
            header
        );

        client.postForEntity(
            "/api/v1/store/{id}/bookmark",
            request,
            Void.class,
            storeId
        );

        // Act
        var response = client.postForEntity(
            "/api/v1/store/{id}/bookmark",
            request,
            Void.class,
            storeId
        );

        // Assert
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST);
    }

    @Test
    void 존재하지_않는_가게에_북마크를_누를_경우_400_Bad_Request_상태코드를_반환한다() {
        // Arrange
        var header = new HttpHeaders();
        header.setBearerAuth(accessToken);

        var request = new HttpEntity<>(
            null,
            header
        );

        // Act
        var response = client.postForEntity(
            "/api/v1/store/{id}/bookmark",
            request,
            void.class,
            10000L
        );

        // Assert
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST);
    }
}
