plugins{
    `java-library`
    `maven-publish`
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
    api(project(":configuration-abstractions"))
    api(project(":dependency-injection-abstractions"))
}