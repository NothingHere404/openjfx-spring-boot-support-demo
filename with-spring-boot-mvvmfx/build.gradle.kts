import java.util.*

plugins {
    java
    application
    alias(libs.plugins.spring.dep.mgr)
    alias(libs.plugins.javamodularity)
    alias(libs.plugins.openjfx)
    alias(libs.plugins.beryx.jlink)
}

application {
    mainModule = "io.gitee.nn.jfxdemo"
    mainClass = "io.gitee.nn.jfxdemo.HelloLauncher"
}

javafx {
    version = libs.versions.javafx.get()
    modules = listOf("javafx.controls", "javafx.fxml")
}

dependencyManagement {
    imports {
        mavenBom(libs.org.springframework.boot.spring.boot.dependencies.get().toString())
    }
}

dependencies {
    implementation(libs.de.saxsys.mvvmfx)

    implementation(libs.org.jetbrains.kotlin.stdlib.jdk8)

    implementation(libs.com.gitee.nn.openjfx.spring.boot.support)

    implementation(libs.org.springframework.boot.spring.boot.starter)

    implementation(libs.io.projectreactor.tools.blockhound)
    implementation(libs.io.micrometer.context.propagation)
    implementation(libs.ch.qos.logback.logback.classic)
    implementation(libs.org.jetbrains.annotations)

    implementation(libs.com.google.guava.guava)

    compileOnly(libs.org.projectlombok.lombok)
    annotationProcessor(libs.org.projectlombok.lombok)
}

jlink {
    imageZip = project.file("${layout.buildDirectory}/distributions/app-${javafx.platform.classifier}.zip")
    options = listOf("--strip-debug", "--compress", "zip-6", "--no-header-files", "--no-man-pages")
    addExtraDependencies(
        "javafx",
        "annotations",
        "rxjava",
        "commons-logging",
        "context-propagation",
        "blockhound",
        "jackson",
        "gson",
        "guava",
        "kotlin"
    )
    launcher {
        name = "jfxdemo"
        jvmArgs = listOf(
            "--add-reads",
            "${jlink.mergedModuleName.get()}=${jlink.moduleName.get()}",
            "--add-reads",
            "${jlink.mergedModuleName.get()}=io.gitee.nn.openjfx.spring.support",
        )
    }
    jpackage {
        jvmArgs = listOf(
            "-Duser.dir={{BIN_DIR}}",
            "--add-reads",
            "${jlink.mergedModuleName.get()}=${jlink.moduleName.get()}",
            "--add-reads",
            "${jlink.mergedModuleName.get()}=io.gitee.nn.openjfx.spring.support",
        )
        imageOptions = listOf("--input", layout.buildDirectory.file("proguard/libs").get().asFile.path)
    }
}

tasks {
    register("mergeSpringFactories") {
        dependsOn("processResources")

        val destinationDir = processResources.get().destinationDir

        val factories = project.configurations.compileClasspath.get().files.filter {
            zipTree(it).filter { item -> item.name.contains("spring.factories") }.any()
        }.map {
            Properties().apply {
                zipTree(it).filter { item -> item.name.contains("spring.factories") }
                    .map { file -> file.inputStream() }
                    .forEach(::load)
            }
        }
        val mergedProps = Properties()
        factories.forEach { props ->
            props.forEach { (key, value) ->
                val oldVal = mergedProps[key]
                mergedProps[key] = if (oldVal != null) "$oldVal,$value" else value
            }
        }

        val content = mergedProps.map { (key, value) ->
            val v = (value as String).replace(",", ",\\\n")
            "$key=$v"
        }.joinToString("\n\n")
        mkdir("$destinationDir/META-INF")
        File("$destinationDir/META-INF/spring.factories").writeText(content)
    }

    register("mergeSpringImports") {
        dependsOn("processResources")

        val destinationDir = processResources.get().destinationDir

        val importsContent = project.configurations.compileClasspath.get().files.filter {
            zipTree(it).filter { item -> item.name.contains("org.springframework.boot.autoconfigure.AutoConfiguration.imports") }
                .any()
        }.map {
            HashSet<String>().apply {
                zipTree(it).filter { item -> item.name.contains("org.springframework.boot.autoconfigure.AutoConfiguration.imports") }
                    .map { file -> file.readLines() }
                    .forEach(::addAll)
            }
        }.flatMap { strings -> strings.map { string -> string.trim() } }.joinToString("\n")

        mkdir("$destinationDir/META-INF/spring")
        File("$destinationDir/META-INF/spring/org.springframework.boot.autoconfigure.AutoConfiguration.imports").writeText(
            importsContent
        )
    }


    jar {
        dependsOn("mergeSpringFactories")
        dependsOn("mergeSpringImports")
    }

    register<proguard.gradle.ProGuardTask>("proguard") {
        delete(layout.buildDirectory.file("proguard"))

        configuration("proguard.pro")

        libraryjars(configurations.compileClasspath.get().files)
        libraryjars("${System.getProperty("java.home")}/jmods/java.base.jmod")
        libraryjars("${System.getProperty("java.home")}/jmods/java.prefs.jmod")


        injars(sourceSets.main.get().output)
        outjars(layout.buildDirectory.file("proguard/classes").get().asFile)
    }

    register("proguardJar", Jar::class) {
        dependsOn("proguard")
        archiveClassifier.set("pro")
        from(layout.buildDirectory.file("proguard/classes").get().asFile)
        doLast {
            mkdir(layout.buildDirectory.file("proguard/libs").get().asFile)
            copy {
                from(project.tasks.named<Jar>("proguardJar").get().archiveFile.get().asFile)
                into(layout.buildDirectory.file("proguard/libs").get().asFile)
            }
        }
    }

    jpackageImage {
        dependsOn("proguardJar")
    }
}
