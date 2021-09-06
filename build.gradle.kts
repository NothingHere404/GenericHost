allprojects {
    group = "io.gitee.nn"
    version = "1.0"
    repositories {
        mavenCentral()
    }
}

subprojects {
    tasks.withType<JavaCompile> {
        sourceCompatibility = "16"
        targetCompatibility = "16"
        options.encoding = "UTF-8"
    }
}