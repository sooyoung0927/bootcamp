# bootcamp

부트캠프에서 Java 기초부터 Spring Boot, 모니터링, 캐시, Python 기반 AI까지 실습한 코드를 모은 저장소입니다.
따로 관리하던 20개 레포를 커밋 기록과 함께 하나로 합쳤습니다.

## 기술 스택

- **Backend**: Java, Spring Boot, Spring Security, JPA, JDBC, Servlet
- **Database / Cache**: MySQL, Caffeine
- **Infra / Monitoring**: Docker, Actuator, Prometheus, Loki, k6
- **AI**: Python, FastAPI, Hugging Face, ChromaDB, LangChain, Gemini

## 눈에 띄는 결과: 로컬 캐시 적용 전후

[16_Cache](./16_Cache)에서 Caffeine 캐시를 적용하고 k6로 비교했습니다.

| 지표 | 적용 전 | 적용 후 |
|---|---:|---:|
| 평균 응답 시간 | 422.91ms | 25.81ms |
| p95 응답 시간 | 599.11ms | 6.76ms |
| 초당 요청 수 | 32.0 | 56.7 |

## Java & Database

| 폴더 | 내용 |
|---|---|
| [01_java](./01_java) | 기본 문법, 제어문, 객체지향, 제네릭과 컬렉션, 예외 처리, 파일 입출력 |
| [02_sql](./02_sql) | DDL/DML, 그룹핑, JOIN, 서브쿼리, VIEW, 인덱스, 트랜잭션 |
| [03_jdbc](./03_jdbc) | 커넥션, PreparedStatement, 계층을 나눈 CRUD 프로젝트 |

## Web & Spring

| 폴더 | 내용 |
|---|---|
| [04_servlet](./04_servlet) | 생명주기, 파라미터 처리, forward/redirect, 쿠키와 세션, 필터 |
| [05_Spring_Core](./05_Spring_Core) | IoC 컨테이너, 의존성 주입, AOP |
| [06_Spring-Web-MVC](./06_Spring-Web-MVC) | 요청 매핑, 뷰 리졸버, 예외 처리, 인터셉터, 파일 업로드 |
| [07_JPA](./07_JPA) | 영속성 컨텍스트, 엔티티 매핑, 연관관계 매핑, 미니 프로젝트 |
| [08_Security-Session](./08_Security-Session) | 세션 인증, JWT 인증(Access/Refresh Token) |
| [09_RESTFul-APIs](./09_RESTFul-APIs) | ResponseEntity, 유효성 검사, HATEOAS, Swagger |

## 안정성 & 설계

| 폴더 | 내용 |
|---|---|
| [10_Logging-Monitoring](./10_Logging-Monitoring) | 전역 예외 처리, AOP 로깅, 커스텀 유효성 검사 |
| [11_TDD](./11_TDD) | 단위 테스트, JPA 테스트, Mockito, 통합 테스트 |
| [12_spring-evnet-async](./12_spring-evnet-async) | 도메인 이벤트, 트랜잭션 이벤트 리스너, 비동기 처리와 실패 재시도 |
| [13_Clean_Architecture](./13_Clean_Architecture) | 강의 도메인을 계층별로 분리한 클린 아키텍처 실습 |

## 인프라 & 성능

| 폴더 | 내용 |
|---|---|
| [14_Monitoring](./14_Monitoring) | Actuator, 커스텀 메트릭, Prometheus, Loki, k6 부하 테스트 |
| [15_Docker-AWS](./15_Docker-AWS) | Docker 네트워크와 볼륨, Spring Boot + MySQL 컨테이너 연결 |
| [16_Cache](./16_Cache) | Spring Cache와 Caffeine, 캐시 적용 전후 성능 비교 |

## Python & AI

| 폴더 | 내용 |
|---|---|
| [17_Python](./17_Python) | 기본 문법, 클래스, 모듈, 예외 처리, 파일 입출력 |
| [18_FastAPI](./18_FastAPI) | 요청/응답 스키마, 라우터와 서비스 분리, 환경 설정 |
| [19_HuggingFace](./19_HuggingFace) | 감정 분석, PDF 문서 분류, 개체명 인식, 요약 API |
| [20_RAG](./20_RAG) | 임베딩, ChromaDB, 청킹, RAG 직접 구현과 LangChain 적용 |
