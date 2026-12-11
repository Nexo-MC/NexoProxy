package com.nexomc.nexoproxy

import com.charleskorn.kaml.Yaml
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.decodeFromString
import kotlinx.serialization.encodeToString
import java.nio.file.Files
import java.nio.file.Path
import kotlin.io.path.writeText

@Serializable
data class NexoConfig(
    val debug: Boolean = false,
    val resourcePacks: Boolean = true,
    val glyphs: Boolean = true,
    @SerialName("resource-pack") val resourcePack: ResourcePack = ResourcePack(),
) {
    @Serializable
    data class ResourcePack(
        @SerialName("remove-on-server-switch") val removeOnServerSwitch: RemoveOnServerSwitch = RemoveOnServerSwitch(),
    )

    @Serializable
    data class RemoveOnServerSwitch(
        val enabled: Boolean = false,
        val servers: List<String> = emptyList(),
    ) {
        // Velocity looks servers up case-insensitively as well
        fun appliesTo(server: String): Boolean = enabled && servers.any { it.equals(server, ignoreCase = true) }
    }

    companion object {
        fun loadConfig(dataDirectory: Path): NexoConfig {
            Files.createDirectories(dataDirectory)
            val configFile = dataDirectory.resolve("config.yml")
            if (Files.notExists(configFile)) {
                NexoProxy::class.java.getResourceAsStream("/config.yml")!!.use { input ->
                    Files.copy(input, configFile)
                }
            }
            return Yaml.default.decodeFromString(configFile.toFile().readText())
        }
    }

    fun saveConfig(dataDirectory: Path) {
        Files.createDirectories(dataDirectory)
        val configFile = dataDirectory.resolve("config.yml")
        configFile.writeText(Yaml.default.encodeToString(this))
    }
}