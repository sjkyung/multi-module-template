plugins {
	kotlin("jvm")
	kotlin("plugin.spring")
}

dependencies {
	// 도메인 계층(엔티티, 리포지토리 등) 기능 사용을 위해 template-domain 모듈 의존성 추가
	implementation(project(":template-domain"))

	implementation("org.springframework.boot:spring-boot-starter")
}