plugins {
    `java-library`
    `maven-publish`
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
}

tasks.getByName<Test>("test") {
    useJUnitPlatform()
}