plugins {
	id("org.springframework.boot")
	kotlin("plugin.spring")
}

dependencies {
	// template-batch 모듈은 template-application 모듈의 비즈니스 로직 사용
	implementation(project(":template-application"))

	implementation("org.springframework.boot:spring-boot-starter-web")
}