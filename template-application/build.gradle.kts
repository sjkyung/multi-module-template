plugins {
	kotlin("jvm")
	kotlin("plugin.spring")
}

dependencies {
	implementation(project(":template-domain"))

	implementation("org.springframework.boot:spring-boot-starter")
}