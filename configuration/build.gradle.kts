import org.gradle.kotlin.dsl.register

plugins{
    `java-library`
    `maven-publish`
}

tasks.register<Jar>("sourcesJar") {
    from(sourceSets.main.get().allJava)
    archiveClassifier.set("sources")
}

publishing.publications.register<MavenPublication>("mavenJava") {
    from(components["java"])
    artifact(tasks.getByName("sourcesJar"))
}

dependencies {
    api(project(":configuration-abstractions"))
}
