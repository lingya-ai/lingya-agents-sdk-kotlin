package cloud.lingya.agents.sdk

import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test
import java.nio.file.Files
import java.nio.file.Path

/** Ensures regenerated public models never silently fall back to untyped JSON containers. */
class StrongModelSourceTest {
    @Test
    fun `production models contain no untyped JSON representations`() {
        val forbidden = listOf(
            Regex("\\bJsonNode\\b") to "JsonNode",
            Regex("\\breadTree\\s*\\(") to "readTree",
            Regex("(?:kotlin\\.collections\\.)?Map\\s*<") to "Map model",
            Regex("(?:kotlin\\.collections\\.)?List\\s*<\\s*Any\\??\\s*>") to "List<Any>",
            Regex("\\bHashMap\\b") to "HashMap inheritance",
            Regex("(?:val|var)\\s+\\w+\\s*:\\s*Any\\??") to "Any property",
        )
        val violations = listOf(Path.of("src/main/kotlin"), Path.of("generated/src/main/kotlin"))
            .flatMap { root -> Files.walk(root).use { paths -> paths.filter { it.toString().endsWith(".kt") }.toList() } }
            .flatMap { source ->
                Files.readAllLines(source).mapIndexedNotNull { index, line ->
                    if (source.fileName.toString() == "ConversationUserMessage.kt" && line.trim().startsWith("val metadata:")) return@mapIndexedNotNull null
                    // Presign metadata is a caller-defined JSON map by protocol design.
                    if (source.fileName.toString() == "GeneratePreSignedUrlInput.kt" && line.trim().startsWith("val metadata:")) return@mapIndexedNotNull null
                    // Object-storage form fields are a string-to-string map by protocol design.
                    if (source.fileName.toString() == "GeneratePreSignedUrlOutput.kt" && line.trim().startsWith("val formFields:")) return@mapIndexedNotNull null
                    // Client-side tools carry caller-defined JSON Schema, arguments, state, and output maps.
                    if (source.fileName.toString() == "ClientToolDefinitionInput.kt" && line.trim().startsWith("val inputSchema:")) return@mapIndexedNotNull null
                    if (source.fileName.toString() == "ClientContextInput.kt" && line.trim().startsWith("val state:")) return@mapIndexedNotNull null
                    if (source.fileName.toString() == "AiChatAwaitingClientActionBriefEvent.kt" && line.trim().startsWith("val arguments:")) return@mapIndexedNotNull null
                    if (source.fileName.toString() == "ClientToolCallStatusOutput.kt" && line.trim().startsWith("val arguments:")) return@mapIndexedNotNull null
                    if (source.fileName.toString() == "ClientToolResultInput.kt" && line.trim().startsWith("val output:")) return@mapIndexedNotNull null
                    forbidden.firstOrNull { (pattern) -> pattern.containsMatchIn(line) }
                        ?.let { (_, label) -> "$source:${index + 1}: $label" }
                }
            }

        assertTrue(violations.isEmpty(), violations.joinToString("\n"))
    }
}
