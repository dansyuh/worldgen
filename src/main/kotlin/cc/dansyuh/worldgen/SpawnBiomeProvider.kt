package cc.dansyuh.worldgen

import org.bukkit.block.Biome
import org.bukkit.generator.BiomeParameterPoint
import org.bukkit.generator.BiomeProvider
import org.bukkit.generator.WorldInfo

class SpawnBiomeProvider(
    private val settings: SpawnSettings,
    private val vanilla: BiomeProvider
) : BiomeProvider() {

    override fun getBiome(worldInfo: WorldInfo, x: Int, y: Int, z: Int): Biome {
        return getSpawnBiome(worldInfo, x, z)
    }

    override fun getBiome(worldInfo: WorldInfo, x: Int, y: Int, z: Int, biomeParameterPoint: BiomeParameterPoint): Biome {
        return getSpawnBiome(worldInfo, x, z)
    }

    override fun getBiomes(worldInfo: WorldInfo): List<Biome> {

        val biomes = vanilla.getBiomes(worldInfo)
        val spawn = settings.getBiome()

        if (biomes.contains(spawn)) {
            return biomes
        }

        return biomes + spawn
    }

    private fun getSpawnBiome(worldInfo: WorldInfo, x: Int, z: Int): Biome {

        if (getDistanceFromOrigin(x, z) <= settings.biomeRadius.toDouble()) {
            return settings.getBiome()
        }

        return vanilla.getBiome(worldInfo, x, 0, z)
    }

}
