plugins {
	java
	id("org.springframework.boot") version "3.5.6"
	id("io.spring.dependency-management") version "1.1.7"
}

group = "com.zad.excellence.transformer.poc"
version = "0.0.1-SNAPSHOT"
description = "Generic XML Transformer Spring Boot Library"

java {
    sourceCompatibility = JavaVersion.VERSION_21
    targetCompatibility = JavaVersion.VERSION_21
}

repositories {
    mavenCentral()
}

dependencies {

        implementation("org.springframework.boot:spring-boot-starter")
        implementation("org.springframework.boot:spring-boot-starter-web")

        // XML processing
        implementation("xerces:xercesImpl:2.12.2")
        implementation("xml-apis:xml-apis:1.4.01")

        // Testing
        testImplementation("org.springframework.boot:spring-boot-starter-test")
    }


    tasks.test {
    useJUnitPlatform()
}

tasks.withType<JavaCompile> {
    options.encoding = "UTF-8"
}

tasks.withType<Test> {
    useJUnitPlatform()
}

tasks.named<Jar>("bootJar") {
    enabled = true // build an executable jar
}
