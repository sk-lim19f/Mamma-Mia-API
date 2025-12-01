# Mamma Mia API

[사이트 링크](https://mamma-mia.site)

## 프로젝트
- **소개**: 맘마미아는 사용자들이 맛집을 발견하고 투표할 수 있는 위치 기반 충무로 맛집 추천 서비스입니다.
- **제공 서비스**: 근처 맛집 검색, 통합 검색, 주간·월간 랭킹, 좋아요·북마크, 챌린지 가게 제보/수정, 마이페이지 통계, 소셜 로그인.
- **기술 포인트**: CQRS + Querydsl 조회 최적화, JWT + Redis 화이트리스트 인증, AWS S3/CloudFront 업로드, 스케줄러 기반 랭킹 스냅샷, 모듈 간 명확한 DTO 네이밍 규칙(Request/Response, Input/Output).

## 기술 스택 (Tech Stack)
- **Backend**: Java 21, Spring Boot 3.5.x, Spring MVC, Spring Security/OAuth2 Resource Server, Spring Data JPA, Querydsl, OpenFeign.
- **Infra**: PostgreSQL(운영), H2(테스트), Redis(토큰 화이트리스트), AWS S3 + CloudFront(이미지), Docker, Amazon ECS(EC2), GitHub Actions CI/CD.
- **Libraries & Tools**: JJWT, Jakarta Validation, Lombok, Springdoc OpenAPI, AWS SDK v2 (S3), Apache Tika/Commons, Gradle Wrapper.

## 아키텍처 / 전체 구조
- **레이어 흐름**: Controller → Executor → Service DTO(Input/Output) → Service → Domain → Repository (CQRS). API DTO는 `*Request/*Response`, 서비스 DTO는 `*Input/*Output` 네이밍.
- **모듈 분리**: `common`(공통 설정/유틸/예외), `auth`(JWT·OIDC·Redis), `member`(회원/약관/프로필·마이페이지), `store`(맛집/챌린지 CQRS, 랭킹 스케줄러), `app`(부트스트랩·조립).
- **조회 최적화**: `store` 모듈은 ReadOnly 엔티티와 Querydsl 리포지토리로 카테고리·시설·영업시간·랭킹을 조인 비용 없이 조회.
- **보안**: 카카오 OIDC 검증, JWT 서명키 주입, Redis 화이트리스트 토큰, CORS 도메인 화이트리스트.
- **OpenAPI**: `springdoc-openapi` 기반 `/swagger-ui/index.html` 제공.

```mermaid
flowchart LR
  Client -->|HTTP| Controller --> Executor --> Service --> Domain --> Repository --> DB[(PostgreSQL/Redis)]
  Service --> S3[(AWS S3)]
  Service --> KakaoOIDC[(Kakao OIDC via Feign)]
```

## 주요 기능
- **스토어 조회/검색**
    - `GET /api/v1/store/nearby`: 사용자 위치 기준 근처 가게 목록, 영업/가격/카테고리 필터, 커서 기반 페이지네이션.
    - `GET /api/v1/store/detail/{id}`: 가게 상세(이미지/메뉴/시설/영업시간/랭킹).
    - `GET /api/v1/store/search`: 이름·카테고리·메뉴 통합 검색.
    - `GET /api/v1/store/rankings`: 주간/월간 랭킹 및 스냅샷.
    - `GET /api/v1/store/bookmark`: 내 북마크 목록(커서 기반), 
    - `GET /api/v1/store/like`: 내가 좋아요한 가게.
    - `GET /api/v1/store/challenge-application/{id}`: 심사 중인 도전 맛집 가게 상세.
- **스토어 명령**
    - `POST /api/v1/store/like`: 가게 좋아요 생성.
    - `POST /api/v1/store/{id}/bookmark`: 북마크 저장
    - `DELETE /api/v1/store/{id}/bookmark`: 북마크 삭제.
    - `POST /api/v1/store/challenge-application`: 도전 맛집 신청.
    - `PATCH /api/v1/store/challenge-application`: 도전 맛집 신청 수정
- **회원/인증**
    - `POST /api/v1/member/social`: 카카오 OIDC 소셜 로그인 → JWT 발급/화이트리스트 저장.
    - `POST /api/v1/member/agreements`: 약관 동의
    - `PATCH /api/v1/member/profile`: 닉네임/프로필 이미지 변경.
    - `POST /api/v1/member/logout`, `POST /api/v1/member/deactivate`: 로그아웃/탈퇴 처리.
- **마이페이지 조회**
    - `GET /api/v1/member/mamma-mia/count`: 내가 누른 좋아요 수.
    - `GET /api/v1/member/bookmarks`: 내 북마크 목록
    - `GET /api/v1/member/mamma-mia`: 내가 좋아요한 가게 목록.
    - `GET /api/v1/member/challenge-application`: 내가 신청한 도전 맛집 가게 목록/상태.
- **헬스체크**: `GET /` 200 OK.

## 프로젝트 구조
```
app/        # Spring Boot 엔트리포인트(Main), 프로파일 로딩, 모듈 조립
common/     # 예외/응답 래퍼, Swagger 설정, JPA/Querydsl 설정, S3 업로드 유틸, @MemberId 리졸버
auth/       # Kakao OIDC Feign 클라이언트, JWT 발급/검증, Redis 화이트리스트 토큰 서비스, SecurityConfig
member/     # 회원 도메인(소셜 가입, 약관, 프로필, 로그아웃/탈퇴), 마이페이지 조회 API
store/      # 맛집/챌린지 CQRS: 조회 API, 좋아요/북마크 명령, 제보 등록·수정, 랭킹 스케줄러, Querydsl 리포지토리
```

## 배포 정보
- **컨테이너**: `deploy/Dockerfile`로 Gradle 빌드 후 BellSoft JRE 21 Alpine 런타임, `dumb-init` 사용.
- **ECS**: `deploy/ecs-taskdef.json` 기반 EC2 모드, `982630148738.dkr.ecr.ap-northeast-2.amazonaws.com/dev-api-server` 이미지, 포트 8080.
- **CI/CD**: `.github/workflows/deploy-ecs.yml`
    - main 브랜치 푸시 또는 수동 트리거 → Docker Buildx(amd64) → ECR 푸시 → Task Definition 렌더 → ECS 서비스 업데이트.

