package baritone.cache;

// Декомпилировано с демаппингом из: baritone/cache/CachedChunk.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public final class CachedChunk {

    // ========== ПОЛЯ ==========
    public final int x;
    private final it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap special;
    private final int[] heightMap;
    public final int z;
    private final switch.sP[] overview;
    public static final int SIZE_IN_BYTES = 16384;
    private final java.util.Map specialBlockLocations;
    public final long cacheTimestamp;
    private final java.util.BitSet data;
    public static final int SIZE = 131072;
    public static final com.google.common.collect.ImmutableSet BLOCKS_TO_KEEP_TRACK_OF;

    // ========== МЕТОДЫ ==========

    private final void setSpecial() {
        // Байткод инструкций: 45
        // Вызовы методов: java.util.Map.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.util.Map$Entry.getValue
        // Доступ к полям: baritone.cache.CachedChunk.specialBlockLocations, baritone.cache.CachedChunk.special
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final java.util.ArrayList getAbsoluteBlocks(java.lang.String arg0) {
        // Байткод инструкций: 53
        // Вызовы методов: java.util.Map.get, java.util.ArrayList.<init>, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next и другие...
        // Доступ к полям: baritone.cache.CachedChunk.specialBlockLocations, baritone.cache.CachedChunk.x, baritone.cache.CachedChunk.z
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void calculateHeightMap() {
        // Байткод инструкций: 63
        // Вызовы методов: baritone.cache.CachedChunk.getPositionIndex, java.util.BitSet.get и другие...
        // Доступ к полям: baritone.cache.CachedChunk.heightMap, baritone.cache.CachedChunk.data
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final java.util.Map getRelativeBlocks() {
        // Байткод инструкций: 3
        // Доступ к полям: baritone.cache.CachedChunk.specialBlockLocations
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final switch.sP[] getOverview() {
        // Байткод инструкций: 3
        // Доступ к полям: baritone.cache.CachedChunk.overview
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int getPositionIndex(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 12
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static void validateSize(java.util.BitSet arg0) {
        // Байткод инструкций: 11
        // Строковые константы: "BitSet of invalid length provi..."
        // Числовые константы: 131072
        // Вызовы методов: java.util.BitSet.size, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    CachedChunk(int arg0, int arg1, java.util.BitSet arg2, switch.sP[] arg3, java.util.Map arg4, long arg5) {
        // Байткод инструкций: 45
        // Вызовы методов: java.lang.Object.<init>, baritone.cache.CachedChunk.validateSize, java.util.Map.isEmpty, it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap.<init>, baritone.cache.CachedChunk.setSpecial
        // Доступ к полям: baritone.cache.CachedChunk.x, baritone.cache.CachedChunk.z, baritone.cache.CachedChunk.data, baritone.cache.CachedChunk.overview, baritone.cache.CachedChunk.heightMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final switch.sP getBlock(int arg0, int arg1, int arg2, switch.FU arg3) {
        // Байткод инструкций: 73
        // Вызовы методов: baritone.cache.CachedChunk.getPositionIndex, baritone.cache.CachedChunk.getType, it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap.get, baritone.api.utils.BlockUtils.stringToBlockRequired, switch.zC.static и другие...
        // Доступ к полям: baritone.cache.CachedChunk.heightMap, baritone.utils.pathing.PathingBlockType.AVOID, baritone.cache.CachedChunk.overview, baritone.cache.CachedChunk.special, baritone.utils.pathing.PathingBlockType.SOLID
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final byte[] toByteArray() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.BitSet.toByteArray
        // Доступ к полям: baritone.cache.CachedChunk.data
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private baritone.utils.pathing.PathingBlockType getType(int arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.BitSet.get, baritone.utils.pathing.PathingBlockType.fromBits
        // Доступ к полям: baritone.cache.CachedChunk.data
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
