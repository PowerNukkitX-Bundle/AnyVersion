plugins {
    alias(libs.plugins.shadow) apply false
}

allprojects {
    group = "org.powernukkitx.anyversion"
    version = "2.10.0"
}

subprojects {
    apply(plugin = "java")

    configure<JavaPluginExtension> {
        toolchain {
            languageVersion = JavaLanguageVersion.of(25)
        }
    }

    tasks.withType<JavaCompile>().configureEach {
        options.encoding = "UTF-8"
        options.release = 21
    }

    repositories {
        mavenLocal()
        maven("https://repo.powernukkitx.org/releases")
        mavenCentral()
        maven("https://www.jitpack.io")
        maven("https://repo.opencollab.dev/maven-releases")
        maven("https://repo.opencollab.dev/maven-snapshots")
    }

    tasks.withType<Test>().configureEach {
        useJUnitPlatform()
    }
}
