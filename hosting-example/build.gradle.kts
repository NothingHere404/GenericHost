plugins {
    java
    application
    id("org.openjfx.javafxplugin") version "0.1.0"
    id("org.javamodularity.moduleplugin") version "1.8.15"
}

application{
    mainClass = "io.github.nn.Program"
}

javafx {
    modules("javafx.graphics", "javafx.controls", "javafx.web")
    version = "24.0.1"
}

dependencies{
    implementation(project(":hosting"))

    implementation("org.apache.tomcat.embed:tomcat-embed-core:11.0.7")
    implementation("org.springframework:spring-webmvc:6.1.14")
    implementation("org.thymeleaf:thymeleaf-spring6:3.1.3.RELEASE")
}