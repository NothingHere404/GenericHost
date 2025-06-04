plugins {
    `java-library`
    `maven-publish`
    id("org.openjfx.javafxplugin") version "0.1.0"
}

tasks.register<Jar>("sourcesJar") {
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

    testImplementation("org.apache.tomcat.embed:tomcat-embed-core:11.0.7")
    testImplementation("org.springframework:spring-webmvc:6.1.14")
    testImplementation("org.thymeleaf:thymeleaf-spring6:3.1.3.RELEASE")

    testImplementation("org.junit.jupiter:junit-jupiter-api:5.7.2")
    testRuntimeOnly("org.junit.jupiter:junit-jupiter-engine:5.7.2")
}

javafx {
    modules("javafx.graphics", "javafx.controls", "javafx.web")
    version = "21.0.2"
}

tasks.getByName<Test>("test") {
    useJUnitPlatform()
}