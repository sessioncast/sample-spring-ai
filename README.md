# SessionCast Spring AI Sample

[SessionCast](https://sessioncast.io)의 Spring AI 통합 샘플 앱입니다.

Spring AI의 표준 `ChatClient`를 사용하여 SessionCast의 BYOAI(Bring Your Own AI) 패턴으로 LLM과 대화하는 예제를 보여줍니다.

```
Spring AI Prompt → SessionCastClient.llmChat() → relay → CLI agent → local LLM → response
```

## Quick Start

### 1. 의존성

```kotlin
// build.gradle.kts
repositories {
    mavenCentral()
    maven { url = uri("https://jitpack.io") }
}

dependencies {
    // SessionCast + Spring Boot
    implementation("com.github.sessioncast.sessioncast-java:sessioncast-spring-boot-starter:1.1.0")

    // SessionCast Spring AI integration
    implementation("com.github.sessioncast:sessioncast-spring-ai:1.0.0")

    // Spring AI
    implementation(platform("org.springframework.ai:spring-ai-bom:1.0.0"))
    implementation("org.springframework.ai:spring-ai-model")
}
```

### 2. 설정

```yaml
# application.yml
sessioncast:
  relay:
    url: wss://relay.sessioncast.io/ws
    token: ${SESSIONCAST_TOKEN}
  agent:
    machine-id: my-server
    auto-connect: true

spring:
  ai:
    sessioncast:
      chat:
        enabled: true
        model: gpt-4o          # optional: CLI agent's default model used if omitted
        temperature: 0.7       # optional
```

### 3. 실행

```bash
# 토큰 설정
export SESSIONCAST_TOKEN=agt_your_token_here

# 실행
./gradlew bootRun
```

## API Endpoints

| Method | Path | Description |
|--------|------|-------------|
| `POST` | `/api/chat` | LLM과 대화 |
| `POST` | `/api/chat/code-review` | 코드 리뷰 요청 |

### Examples

```bash
# 일반 대화
curl -X POST http://localhost:8080/api/chat \
  -H 'Content-Type: application/json' \
  -d '{"message": "What is Spring Boot?"}'

# 코드 리뷰
curl -X POST http://localhost:8080/api/chat/code-review \
  -H 'Content-Type: application/json' \
  -d '{"code": "public class UserService { public User getUser(int id) { return users.get(id); } }"}'
```

## How It Works

1. `ChatController`에서 Spring AI의 `ChatClient`를 사용
2. `SessionCastChatModel`이 Spring AI `Prompt`를 `LlmChatRequest`로 변환
3. `SessionCastClient.llmChat()`이 relay를 통해 CLI agent로 전송
4. CLI agent가 사용자의 로컬 LLM에 전달하고 응답을 반환
5. 응답이 Spring AI `ChatResponse`로 변환되어 반환

## Project Structure

```
src/main/java/io/sessioncast/sample/
├── SampleApplication.java    # Spring Boot entry point
└── ChatController.java       # REST API using Spring AI ChatClient
```

## Requirements

- Java 17+
- SessionCast agent token ([get one here](https://account.sessioncast.io))
- CLI agent running with LLM configured

## Related

- [sessioncast-java](https://github.com/sessioncast/sessioncast-java) - Java SDK
- [sessioncast-spring-ai](https://github.com/sessioncast/sessioncast-spring-ai) - Spring AI integration
- [sample-spring-boot](https://github.com/sessioncast/sample-spring-boot) - Spring Boot sample

## License

MIT License
