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
    api(project(":configuration"))
    api(project(":hosting-abstractions"))
    api(project(":dependency-injection"))
    testImplementation("org.junit.jupiter:junit-jupiter-api:5.7.2")
    testRuntimeOnly("org.junit.jupiter:junit-jupiter-engine:5.7.2")
}

tasks.getByName<Test>("test") {
    useJUnitPlatform()
}