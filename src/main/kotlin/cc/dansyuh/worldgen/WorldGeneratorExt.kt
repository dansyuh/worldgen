package cc.dansyuh.worldgen

import io.papermc.paper.registry.RegistryAccess
import io.papermc.paper.registry.RegistryKey
import org.bukkit.Material
import org.bukkit.NamespacedKey
import org.bukkit.block.Biome
import org.bukkit.generator.ChunkGenerator
import kotlin.math.sqrt

fun getDistanceFromOrigin(x: Int, z: Int): Double {
    val dx = x.toDouble()
    val dz = z.toDouble()
    return sqrt((dx * dx) + (dz * dz))
}

fun getBlendFade(distance: Double, flatRadius: Double, blendRadius: Double): Double {

    if (blendRadius <= 0.0 || distance <= flatRadius) {
        return 0.0
    }

    val t = ((distance - flatRadius) / blendRadius).coerceIn(0.0, 1.0)
    return t * t * (3.0 - (2.0 * t))
}

fun isChunkWithinRadius(chunkX: Int, chunkZ: Int, radius: Double): Boolean {
    val minX = chunkX shl 4
    val minZ = chunkZ shl 4
    val closestX = 0.coerceIn(minX, minX + 15)
    val closestZ = 0.coerceIn(minZ, minZ + 15)
    return getDistanceFromOrigin(closestX, closestZ) <= radius
}

fun findBiome(name: String): Biome? {

    val raw = name.trim().lowercase().replace(' ', '_')
    val key = (if (':' in raw) NamespacedKey.fromString(raw) else NamespacedKey.minecraft(raw)) ?: return null

    return try {
        RegistryAccess.registryAccess().getRegistry(RegistryKey.BIOME).get(key)
    } catch (_: IllegalStateException) {
        null
    } catch (_: IllegalArgumentException) {
        null
    }
}

fun ChunkGenerator.ChunkData.getHighestSolid(x: Int, z: Int): Int? {

    for (y in (maxHeight - 1) downTo minHeight) {

        if (!getType(x, y, z).isAir) {
            return y
        }

    }

    return null
}

fun ChunkGenerator.ChunkData.gradeColumn(x: Int, z: Int, surface: Int, top: Int) {

    val minY = minHeight
    val floor = getSolidFloor(x, z, top)
    val clearTo = maxOf(top, surface)

    for (y in (surface + 1)..clearTo) {

        if (getType(x, y, z) != Material.BEDROCK) {
            setBlock(x, y, z, Material.AIR)
        }

    }

    val crust = (surface - 3).coerceAtLeast(minY)

    for (y in (floor + 1) until crust) {

        if (getType(x, y, z).isOpenTerrain()) {
            setBlock(x, y, z, Material.STONE)
        }

    }

    for (y in crust until surface) {

        if (getType(x, y, z) != Material.BEDROCK) {
            setBlock(x, y, z, Material.DIRT)
        }

    }

    if (getType(x, surface, z) != Material.BEDROCK) {
        setBlock(x, surface, z, Material.GRASS_BLOCK)
    }
}

private fun ChunkGenerator.ChunkData.getSolidFloor(x: Int, z: Int, top: Int): Int {

    var y = top

    while (y > minHeight && getType(x, y, z).isOpenTerrain()) {
        y--
    }

    return y
}

private fun Material.isOpenTerrain(): Boolean {
    return isAir || this == Material.WATER || this == Material.LAVA
}
