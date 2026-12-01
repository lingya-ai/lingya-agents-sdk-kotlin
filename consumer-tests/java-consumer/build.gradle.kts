plugins {
    java
}

dependencies {
    implementation("cloud.lingya:lingya-agents-sdk:1.1.0")
}

java {
    toolchain.languageVersion.set(JavaLanguageVersion.of(17))
}
