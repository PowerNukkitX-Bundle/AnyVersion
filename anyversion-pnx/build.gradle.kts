plugins {
    java
    alias(libs.plugins.shadow)
}

tasks.processResources {
    filesMatching("plugin.yml") {
        expand("version" to project.version)
    }
}

dependencies {
    implementation(project(":anyversion-api"))

    compileOnly(libs.server)
    compileOnly(libs.bedrock.connection)
    compileOnly(libs.okaeri.configs.core)

    compileOnly(libs.lombok)
    annotationProcessor(libs.lombok)

    testImplementation(libs.server)
    testImplementation(libs.bedrock.connection)
    testImplementation(libs.junit.jupiter)
    testRuntimeOnly(libs.junit.platform.launcher)
}

tasks.shadowJar {
    archiveBaseName = "AnyVersion"
    archiveClassifier = ""
    archiveVersion = ""
}

tasks.build {
    dependsOn(tasks.shadowJar)
}
