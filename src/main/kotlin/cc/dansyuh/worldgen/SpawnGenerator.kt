package cc.dansyuh.worldgen

import org.bukkit.World
import org.bukkit.generator.BiomeProvider
import org.bukkit.generator.ChunkGenerator
import org.bukkit.generator.WorldInfo
import kotlin.math.roundToInt
import java.util.Random

class SpawnGenerator(private val settings: SpawnSettings) : ChunkGenerator() {

    override fun shouldGenerateNoise(): Boolean {
        return true
    }

    override fun shouldGenerateSurface(): Boolean {
        return true
    }

    override fun shouldGenerateCaves(): Boolean {
        return true
    }

    override fun shouldGenerateDecorations(): Boolean {
        return true
    }

    override fun shouldGenerateMobs(): Boolean {
        return true
    }

    override fun shouldGenerateStructures(): Boolean {
        return true
    }

    override fun getDefaultBiomeProvider(worldInfo: WorldInfo): BiomeProvider? {

        if (worldInfo.environment != World.Environment.NORMAL || settings.biomeRadius <= 0) {
            return null
        }

        return SpawnBiomeProvider(settings, worldInfo.vanillaBiomeProvider())
    }

    override fun generateCaves(worldInfo: WorldInfo, random: Random, chunkX: Int, chunkZ: Int, chunkData: ChunkData) {

        if (worldInfo.environment != World.Environment.NORMAL) {
            return
        }

        if (!isChunkWithinRadius(chunkX, chunkZ, settings.blendEdge.toDouble())) {
            return
        }

        val minY = chunkData.minHeight
        val maxY = chunkData.maxHeight
        val surface = settings.surfaceY.coerceIn(minY + 4, maxY - 2)

        for (x in 0 until 16) {

            for (z in 0 until 16) {

                val worldX = (chunkX shl 4) + x
                val worldZ = (chunkZ shl 4) + z
                val distance = getDistanceFromOrigin(worldX, worldZ)

                if (distance > settings.blendEdge.toDouble()) {
                    continue
                }

                val top = chunkData.getHighestSolid(x, z) ?: continue
                val fade = getBlendFade(distance, settings.flatRadius.toDouble(), settings.blendRadius.toDouble())
                val target = (surface + (top - surface) * fade).roundToInt()

                if (target == top) {
                    continue
                }

                chunkData.gradeColumn(x, z, target.coerceIn(minY + 1, maxY - 1), top)
            }

        }

    }

}
