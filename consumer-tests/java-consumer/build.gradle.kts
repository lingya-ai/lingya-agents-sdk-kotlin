plugins {
    java
}

val sdkVersion = rootProject.extra["sdkVersion"] as String

dependencies {
    implementation("cloud.lingya:lingya-agents-sdk:$sdkVersion")
}

java {
    toolchain.languageVersion.set(JavaLanguageVersion.of(17))
}
