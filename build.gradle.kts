plugins {
    id("java")
}

group = "org.example"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

val junitVersion = "5.11.2"
val assertjVersion = "3.26.3"
val allureVersion = "2.28.1"
val aspectjweaverVersion = "1.9.22"
val selenideVersion = "7.4.0"
val lombokVersion = "1.18.32"

dependencies {
    // JUnit 5
    testImplementation(platform("org.junit:junit-bom:$junitVersion"))
    testImplementation("org.junit.jupiter:junit-jupiter")

    // AssertJ
    testImplementation("org.assertj:assertj-core:$assertjVersion")

    // Allure
    testImplementation(platform("io.qameta.allure:allure-bom:$allureVersion"))
    testImplementation("io.qameta.allure:allure-junit5")
    testImplementation("io.qameta.allure:allure-rest-assured")
    testImplementation("io.qameta.allure:allure-selenide")
    testImplementation("org.aspectj:aspectjweaver:$aspectjweaverVersion")

    // Selenide
    testImplementation("com.codeborne:selenide:$selenideVersion")

    // Lombok
    compileOnly("org.projectlombok:lombok:$lombokVersion")
    annotationProcessor("org.projectlombok:lombok:$lombokVersion")
    testCompileOnly("org.projectlombok:lombok:$lombokVersion")
    testAnnotationProcessor("org.projectlombok:lombok:$lombokVersion")
}

java {
    sourceCompatibility = JavaVersion.VERSION_21
}

tasks.withType<JavaCompile> {
    options.encoding = "UTF-8"
}

tasks.withType<Test> {
    jvmArgs = listOf("-Dfile.encoding=UTF-8", "-Xmx2g", "-Xms1g")

    useJUnitPlatform()

    testLogging {
        events("passed", "skipped", "failed")
    }
}