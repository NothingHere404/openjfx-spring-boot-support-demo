pluginManagement {
    repositories {
        maven(url = "https://maven.aliyun.com/repository/public")
        gradlePluginPortal()
    }
}

rootProject.name = "openjfx-spring-boot-support-demo"
include("with-spring")
include("with-spring-mvvmfx")
include("with-spring-boot")
include("with-spring-boot-mvvmfx")
