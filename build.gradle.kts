plugins {
	java
	id("org.springframework.boot") version "3.5.5"
	id("io.spring.dependency-management") version "1.1.7"
	id("io.gatling.gradle") version "3.10.5"
	id("io.freefair.lombok") version "8.6"
}

group = "com.example"
version = "0.0.1-SNAPSHOT"
description = "Demo project for Spring Boot"

java {
	toolchain {
		languageVersion = JavaLanguageVersion.of(21)
	}
}

repositories {
	mavenCentral()
}

dependencies {
	implementation("org.springframework.boot:spring-boot-starter-web")

	// Gatling dependencies
	gatling("io.gatling.highcharts:gatling-charts-highcharts:3.10.5")
	gatling("io.gatling:gatling-app:3.10.5")
	gatling("io.gatling:gatling-recorder:3.10.5")

	// Lombok
	compileOnly("org.projectlombok:lombok:1.18.30")
	annotationProcessor("org.projectlombok:lombok:1.18.30")

	testImplementation("org.springframework.boot:spring-boot-starter-test")
	testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

tasks.withType<Test> {
	useJUnitPlatform()
}

gatling {
	// Configurações do Gatling
	logHttp = io.gatling.gradle.LogHttp.ALL

//	simulations {
//		include("**/*Simulation.java")
//	}
}