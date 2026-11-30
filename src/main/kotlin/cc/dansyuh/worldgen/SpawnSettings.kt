package cc.dansyuh.worldgen

import org.bukkit.block.Biome
import org.bukkit.plugin.java.JavaPlugin

data class SpawnSettings(
    val biome: String,
    val biomeRadius: Int,
    val flatRadius: Int,
    val blendRadius: Int,
    val surfaceY: Int
) {

    @Volatile
    private var resolved: Biome? = null

    val blendEdge: Int = flatRadius + blendRadius

    fun getBiome(): Biome {

        resolved?.let { return it }

        val biome = findBiome(this.biome)

        if (biome != null) {
            resolved = biome
            return biome
        }

        return Biome.PLAINS
    }

    companion object {

        fun load(plugin: JavaPlugin): SpawnSettings {
            val config = plugin.config

            return SpawnSettings(
                biome = config.getString("biome") ?: "PLAINS",
                biomeRadius = config.getInt("biome-radius", 500).coerceAtLeast(0),
                flatRadius = config.getInt("flat-radius", 150).coerceAtLeast(0),
                blendRadius = config.getInt("blend-radius", 100).coerceAtLeast(0),
                surfaceY = config.getInt("surface-y", 64)
            )
        }

    }

}
