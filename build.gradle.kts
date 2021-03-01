allprojects {
    group = "io.gitee.nn"
    version = "1.0"
}

subprojects {
    apply(plugin = "java-library")
    apply(plugin = "maven")

    tasks.withType<JavaCompile> {
        sourceCompatibility = "1.8"
        targetCompatibility = "1.8"
    }
}