plugins {
    java
    id("org.springframework.boot") version "3.4.1"
    id("io.spring.dependency-management") version "1.1.7"
}

group = "io.sessioncast.sample"
version = "1.0.0"

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(17)
    }
}

repositories {
    mavenCentral()
    maven { url = uri("https://jitpack.io") }
}

dependencies {
    implementation("org.springframework.boot:spring-boot-starter-web")

    // SessionCast Spring Boot Starter (provides SessionCastClient bean)
    implementation("com.github.sessioncast.sessioncast-java:sessioncast-spring-boot-starter:${property("sessioncastJavaVersion")}")

    // SessionCast Spring AI integration (provides SessionCastChatModel bean)
    implementation("com.github.sessioncast:sessioncast-spring-ai:${property("sessioncastSpringAiVersion")}")

    // Spring AI
    implementation(platform("org.springframework.ai:spring-ai-bom:${property("springAiVersion")}"))
    implementation("org.springframework.ai:spring-ai-model")
    implementation("org.springframework.ai:spring-ai-client-chat")

    testImplementation("org.springframework.boot:spring-boot-starter-test")
}

tasks.withType<Test> {
    useJUnitPlatform()
}
