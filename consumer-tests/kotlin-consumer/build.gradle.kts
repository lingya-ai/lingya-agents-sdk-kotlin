plugins {
    kotlin("jvm")
}

val sdkVersion = rootProject.extra["sdkVersion"] as String

dependencies {
    implementation("cloud.lingya:lingya-agents-sdk:$sdkVersion")
}

kotlin {
    jvmToolchain(17)
}
