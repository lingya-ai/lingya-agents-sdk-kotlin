import java.io.StringReader
import java.util.Properties

plugins {
    kotlin("jvm") version "2.3.21" apply false
}

val parentPropsText = providers.fileContents(layout.projectDirectory.file("../gradle.properties")).asText.get()
val sdkVersion = Properties().apply { load(StringReader(parentPropsText)) }.getProperty("version")
    ?: error("Missing version property in ../gradle.properties")

extra["sdkVersion"] = sdkVersion
