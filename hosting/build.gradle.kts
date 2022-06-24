plugins {
    `java-library`
    `maven-publish`
    id("org.openjfx.javafxplugin") version "0.0.13"
}

tasks.create("sourcesJar", Jar::class) {
    from(sourceSets.main.get().allJava)
    archiveClassifier.set("sources")
}

publishing.publications.create("mavenJava", MavenPublication::class) {
    from(components["java"])
    artifact(tasks.getByName("sourcesJar"))
}

dependencies {
    api(project(":configuration"))
    api(project(":hosting-abstractions"))
    api(project(":dependency-injection"))

    testImplementation("org.apache.tomcat.embed:tomcat-embed-core:9.0.64")
    testImplementation("org.springframework:spring-webmvc:5.3.21")
    testImplementation("org.thymeleaf:thymeleaf-spring5:3.0.15.RELEASE")

    testImplementation("org.junit.jupiter:junit-jupiter-api:5.7.2")
    testRuntimeOnly("org.junit.jupiter:junit-jupiter-engine:5.7.2")
}

javafx {
    modules("javafx.graphics", "javafx.controls", "javafx.web")
    version = "17.0.2"
}

tasks.getByName<Test>("test") {
    useJUnitPlatform()
}