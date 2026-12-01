# spring-rest-api-examples

"RESTful APIs 설계와 구현" 교안의 예제 코드입니다. Spring Boot 4.1.2, Java 21 기준이고, 데이터는 데이터베이스 대신 메모리(Map)에 저장합니다.

## 저장소 구성

```
spring-rest-api-examples/
├── rest-demo/        실습 프로젝트(게시글, 댓글 API). 여러 장에 걸쳐 함께 봅니다.
└── examples/
    ├── ch02/ ~ ch14/ 장별 개념 예제. 장마다 독립된 Gradle 프로젝트입니다.
```

- `rest-demo`는 교안 7장부터 본격적으로 다루는 실습 프로젝트입니다. 1, 3, 5장 예제(`product`, `book`, `ch05` 패키지)도 이 프로젝트 안에 함께 들어 있습니다.
- `examples/chNN`은 rest-demo 밖에서 개념을 보여 주는 예제입니다. 장마다 따로 실행하는 프로젝트라 다른 장과 클래스 이름이 겹쳐도 됩니다. 교안 코드 첫 줄의 `// 파일: src/main/java/...` 경로는 그 장 프로젝트 안의 경로입니다.
- 저장소는 완성본입니다. 7장 시점에 열어 봐도 10장의 예외 처리, 13장의 Swagger 애너테이션, 14장의 REST Docs 테스트가 이미 들어 있습니다.

## 폴더와 교안 장

| 장 | 제목 | 예제 위치 |
| --- | --- | --- |
| 1 | REST의 탄생 배경과 개념 | `rest-demo` 의 `product` 패키지 (`GET /api/products/{id}`, ETag와 Cache-Control) |
| 2 | REST의 6대 제약조건 | `examples/ch02` (`api-gateway/` 폴더는 별도 Gateway 프로젝트의 설정 파일만 있음) |
| 3 | 실용적인 REST와 Open API | `rest-demo` 의 `book` 패키지와 `BookDocsTest` (`GET /api/v1/books`) |
| 4 | 리소스 중심 API 설계 | `examples/ch04`, `rest-demo/http/api.http` |
| 5 | HTTP 메서드, 상태 코드, 헤더 | `rest-demo` 의 `ch05` 패키지 (`/api/users`) |
| 6 | API 응답 설계 | `rest-demo` 의 `common/ErrorResponse`, `application.yml` / 응답 래퍼 예제는 `examples/ch06` |
| 7 | @RestController와 ResponseEntity | `rest-demo` 의 `article/ArticleController` / `examples/ch07` |
| 8 | 요청 처리와 검증 | `rest-demo` 의 `article` 패키지 / `examples/ch08` |
| 9 | 응답 처리와 JSON 직렬화 | `rest-demo` 의 `ArticleDtos`, `application.yml` / `examples/ch09` |
| 10 | 예외 처리와 @RestControllerAdvice | `rest-demo` 의 `common` 패키지 / `examples/ch10` |
| 11 | 리소스 간 관계 처리 | `rest-demo` 의 `comment` 패키지 |
| 12 | HATEOAS와 API 버전 관리 | `rest-demo` 의 `article/ArticleV2Controller` / `examples/ch12` |
| 13 | Swagger UI로 문서 만들기 | `rest-demo` 의 `config/OpenApiConfig`, `application-prod.yml` / `examples/ch13` |
| 14 | REST Docs와 문서화 전략 | `rest-demo` 의 `ArticleDocsTest`, `src/docs/asciidoc/index.adoc` / `examples/ch14` |
| 15 | 정리와 복습 | `rest-demo` 전체, `rest-demo/run-check.sh` |

## 실행 방법

필요한 것: JDK 21. Gradle은 설치하지 않아도 됩니다. 각 프로젝트 폴더에 들어 있는 Gradle 래퍼(`gradlew`, Gradle 8.14.3)가 처음 실행할 때 내려받습니다.

명령은 프로젝트 폴더(`rest-demo` 또는 `examples/chNN`) 안에서 실행합니다. Windows에서는 `./gradlew` 대신 `gradlew.bat`을 씁니다. IntelliJ에서는 실행할 프로젝트 폴더 하나를 엽니다(`rest-demo`와 `examples/chNN`이 각각 독립된 Gradle 프로젝트입니다).

### rest-demo

```bash
cd rest-demo
./gradlew bootRun        # 서버 실행 (http://localhost:8080)
./gradlew test           # API 테스트와 REST Docs 문서 조각 생성
./gradlew asciidoctor    # 문서 HTML 생성 (build/docs/asciidoc/index.html)
./gradlew build          # 테스트, 문서, 실행 jar(build/libs/rest-demo-1.0.0.jar)까지 한 번에
java -jar build/libs/rest-demo-1.0.0.jar   # jar 안의 문서: http://localhost:8080/docs/index.html
```

- Swagger UI: http://localhost:8080/swagger-ui.html , OpenAPI JSON: http://localhost:8080/v3/api-docs
- `http/api.http`: IntelliJ HTTP Client로 바로 보낼 수 있는 요청 모음입니다.
- `run-check.sh`: 서버를 실행한 뒤 다른 터미널에서 `bash run-check.sh`로 실행하면 교안에 적힌 HTTP 동작(상태 코드, 헤더, 응답 모양) 31가지를 실제 요청으로 확인합니다. 다른 포트를 쓰면 `PORT=8081 bash run-check.sh`처럼 실행합니다.
- 서버를 다시 시작하면 데이터는 처음 상태(게시글 3개, 댓글 3개)로 돌아갑니다.

### examples/chNN

```bash
cd examples/ch08
./gradlew bootRun        # 예제 서버 실행 (http://localhost:8080)
./gradlew test           # 테스트가 있는 장(ch14)만 해당
```

장별로 알아 둘 점:

- ch02: `spring-boot-starter-security`가 들어 있어 기본 보안 설정이 모든 요청에 로그인을 요구합니다. 2장 코드는 구조를 보여 주는 예시이고, `MyPageController`가 동작하려면 JWT를 검증하는 보안 설정이 따로 필요합니다(Spring Security 토픽에서 다룹니다). `api-gateway/src/main/resources/application.yml`은 Spring Cloud Gateway 프로젝트의 설정 예시라 빌드하지 않습니다.
- ch06: 응답 래퍼 클래스(`ApiResponse`, `ApiError`, `ValidationError`)와 전역 예외 처리기만 있습니다. rest-demo에는 넣지 않습니다(rest-demo는 성공 응답을 감싸지 않고, 실패 응답은 `ErrorResponse` 하나로 통일합니다).
- ch07: `YamlMessageConverter`가 `application/x-yaml` 형식을 처리합니다. 이 장의 `WebConfig`가 컨버터를 등록합니다.
- ch09: 3-1 파일 다운로드 예제는 프로젝트 폴더의 `files/` 폴더에서 파일을 읽습니다(`GET /download/report.txt`). 3-2 XML 응답에는 `jackson-dataformat-xml` 의존성이 들어 있습니다.
- ch14: `./gradlew asciidoctor`를 실행하면 테스트를 먼저 실행하고, 테스트가 만든 문서 조각으로 `build/docs/asciidoc/index.html`을 만듭니다.

## 교안 코드와의 관계

교안에는 그 장에서 설명하는 코드만 싣고, 프로젝트 전체 파일은 이 저장소에 둡니다. 교안 코드 블록 첫 줄의 `// 파일:` 주석은 교안 표기라서 저장소 파일에는 없습니다. 교안이 잘못된 예나 빈칸(TODO) 연습 코드를 보여 주는 곳에서는 저장소에 완성한 코드가 들어 있습니다.
