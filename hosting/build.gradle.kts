dependencies {
    compile(project(":configuration"))
    compile(project(":hosting-abstractions"))
    compile(project(":dependency-injection"))
    testImplementation("org.junit.jupiter:junit-jupiter-api:5.6.0")
    testRuntimeOnly("org.junit.jupiter:junit-jupiter-engine")
}

tasks.getByName<Test>("test") {
    useJUnitPlatform()
}