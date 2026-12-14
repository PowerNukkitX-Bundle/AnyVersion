plugins {
    java
}

dependencies {
    compileOnly(libs.bedrock.connection)
    compileOnly(libs.fastutil)
    compileOnly(libs.gson)
    compileOnly(libs.jetbrains.annotations)

    compileOnly(libs.lombok)
    annotationProcessor(libs.lombok)

    testImplementation(libs.bedrock.connection)
    testImplementation(libs.junit.jupiter)
    testRuntimeOnly(libs.junit.platform.launcher)
}
