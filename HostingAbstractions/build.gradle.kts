plugins {
    `java-library`
    maven
}

group = rootProject.group
version = rootProject.version

dependencies {
    api(project(":ConfigurationAbstractions"))
    api(project(":DependencyInjectionAbstractions"))
}