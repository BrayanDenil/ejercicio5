plugins {
    id 'java'
    id 'org.springframework.boot' version '3.3.2'   // Última versión estable de Spring Boot
    id 'io.spring.dependency-management' version '1.1.5'
}

group = 'gt.edu.miumg'
version = '0.0.1-SNAPSHOT'

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(17) // Usa 17 o la versión que tengas instalada
    }
}

repositories {
    mavenCentral()
}

dependencies {
    // Spring Web: permite usar @RestController, @GetMapping, etc.
    implementation 'org.springframework.boot:spring-boot-starter-web'

    // Para pruebas unitarias
    testImplementation 'org.springframework.boot:spring-boot-starter-test'
}

tasks.named('test') {
    useJUnitPlatform()
}