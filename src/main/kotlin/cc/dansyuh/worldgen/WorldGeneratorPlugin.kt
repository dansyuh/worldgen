package cc.dansyuh.worldgen

import org.bukkit.World
import org.bukkit.event.EventHandler
import org.bukkit.event.Listener
import org.bukkit.event.world.WorldInitEvent
import org.bukkit.generator.ChunkGenerator
import org.bukkit.plugin.java.JavaPlugin

class WorldGeneratorPlugin : JavaPlugin(), Listener {

    private lateinit var settings: SpawnSettings

    override fun onEnable() {

        settings = loadSettings()
        server.pluginManager.registerEvents(this, this)
        logger.info(
            "Spawn biome ${settings.biome} for ${settings.biomeRadius} blocks. " +
                "Terrain flattens to Y ${settings.surfaceY} for ${settings.flatRadius} blocks, " +
                "then blends across ${settings.blendRadius}."
        )
    }

    @EventHandler
    private fun onWorldInit(event: WorldInitEvent) {

        val world = event.world

        if (world.environment != World.Environment.NORMAL) {
            return
        }

        if (world.generator is SpawnGenerator && world.biomeProvider != null) {
            logger.info("${world.name} is using the spawn generator.")
            return
        }

        logger.warning(
            "${world.name} is not using WorldGen. In bukkit.yml set worlds.${world.name}.generator to WorldGen, then delete that world's region files."
        )
    }

    override fun getDefaultWorldGenerator(worldName: String, id: String?): ChunkGenerator {

        if (!::settings.isInitialized) {
            settings = loadSettings()
        }

        logger.info("Using the spawn generator for $worldName.")
        return SpawnGenerator(settings)
    }

    private fun loadSettings(): SpawnSettings {
        saveDefaultConfig()
        return SpawnSettings.load(this)
    }

}
