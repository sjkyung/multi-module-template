// → 모든 서브 모듈에 공통으로 적용됩니다.
plugins {
    kotlin("jvm") version "1.9.25"             // Kotlin JVM 플러그인 (Java 바이트코드로 컴파일)
    kotlin("plugin.spring") version "1.9.25"   // Spring과 Kotlin 통합 지원 (예: open class 처리)
    kotlin("plugin.jpa") version "1.9.25"      // JPA와 Kotlin 통합 지원 (예: no-arg 생성자)
    id("org.springframework.boot") version "3.5.5"       // Spring Boot 실행 모듈용 플러그인
    id("io.spring.dependency-management") version "1.1.7" // Spring Dependency 관리 플러그인
}

allprojects {
    group = "com.example"          // 공통 groupId
    version = "0.0.1-SNAPSHOT"     // 공통 버전 (모든 모듈 공통)

    repositories {
        mavenCentral()             // Maven Central에서 라이브러리 다운로드
    }
}

subprojects {
    //모든 서브모듈에 공통 적용되는 플러그인
    apply(plugin = "kotlin")           // Kotlin 기본 플러그인
    apply(plugin = "kotlin-spring")    // Kotlin + Spring 관련 확장
    apply(plugin = "kotlin-jpa")       // Kotlin + JPA 관련 확장
    apply(plugin = "io.spring.dependency-management") // 스프링 의존성 버전 관리
    apply(plugin = "org.springframework.boot")        // Boot 플러그인 (실행 모듈/라이브러리 모듈 모두 적용됨)

    //모든 서브모듈에서 공통으로 쓰는 의존성
    dependencies {
        implementation("org.jetbrains.kotlin:kotlin-reflect") // Kotlin 리플렉션 (Spring 필수)
        implementation("com.fasterxml.jackson.module:jackson-module-kotlin") // Jackson Kotlin 지원

        testImplementation("org.springframework.boot:spring-boot-starter-test") // 스프링 테스트 기본 세트
        testImplementation("org.jetbrains.kotlin:kotlin-test-junit5") // Kotlin용 JUnit5 확장
        testRuntimeOnly("org.junit.platform:junit-platform-launcher") // JUnit 플랫폼 런처
    }

    kotlin { //Kotlin 컴파일러 및 JVM Toolchain 공통 설정
        jvmToolchain(21) // Java 21 버전을 모든 모듈 공통 적용
        compilerOptions {
            freeCompilerArgs.addAll("-Xjsr305=strict")
            // 자바 어노테이션(JSR-305) 기반 null-safety를 엄격 모드로 적용
        }
    }

    tasks.withType<Test> { //모든 모듈의 테스트 공통 설정
        useJUnitPlatform() // JUnit5 플랫폼 사용
    }
}

// 루트 프로젝트는 실행 가능한 JAR을 만들지 않음
// 실행 가능한 JAR(bootJar, jar)을 만들지 않도록 비활성화
tasks.named<Jar>("jar") {
    enabled = false
}

tasks.named<org.springframework.boot.gradle.tasks.bundling.BootJar>("bootJar") {
    enabled = false
}


