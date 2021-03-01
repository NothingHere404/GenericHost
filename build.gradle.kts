allprojects {
    group = "io.gitee.nn"
    version = "1.0"
}

subprojects {
    apply(plugin = "java")
    apply(plugin = "maven")

    tasks.withType<JavaCompile> {
        sourceCompatibility = JavaVersion.VERSION_11.name
        targetCompatibility = JavaVersion.VERSION_11.name
    }
}