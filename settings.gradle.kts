dependencyResolutionManagement {
    repositories {
        maven("https://maven.aliyun.com/repository/public")
        maven("https://jitpack.io")
        mavenCentral()
    }
}

rootProject.name = "GenericHost"

include("configuration")
include("configuration-abstractions")
include("dependency-injection")
include("dependency-injection-abstractions")
include("hosting")
include("hosting-abstractions")
include("system")
include("hosting-example")
