plugins {
    `java-library`
}

group = rootProject.group
version = rootProject.version

dependencies {
    api(project(":ConfigurationAbstractions"))
    api(project(":DependencyInjectionAbstractions"))
}