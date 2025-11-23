buildscript {
    repositories {
        gradlePluginPortal()
    }
    dependencies {
        classpath("com.guardsquare:proguard-gradle:7.8.1")
    }
}

allprojects {
    group = "io.gitee.n__n"
    version = "1.0.0"

    repositories {
        maven(url = "https://maven.aliyun.com/repository/public")
        maven(url = "https://jitpack.io")
        mavenCentral()
        mavenLocal()
    }
}
