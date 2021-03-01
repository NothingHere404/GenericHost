allprojects {
    group = "io.gitee.nn"
    version = "1.0"
    repositories {
        jcenter()
        mavenCentral()
    }
}

subprojects {
    apply(plugin = "java")
    apply(plugin = "maven")

    tasks.withType<JavaCompile> {
        sourceCompatibility = "11"
        targetCompatibility = "11"
    }
}