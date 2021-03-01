plugins {
    `java-library`
    maven
}

group = rootProject.group
version = rootProject.version
java{
    sourceCompatibility = JavaVersion.VERSION_1_8
    targetCompatibility = JavaVersion.VERSION_1_8
}

dependencies {
    api(project(":ConfigurationAbstractions"))
    api(project(":DependencyInjectionAbstractions"))
}