package baritone.cache;

// Декомпилировано с демаппингом из: baritone/cache/CachedRegion.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public final class CachedRegion implements baritone.api.cache.ICachedRegion {

    // ========== ПОЛЯ ==========
    private static final int CACHED_REGION_MAGIC = 456022910;
    private boolean hasUnsavedChanges;
    private final switch.FU dimension;
    private static final byte CHUNK_NOT_PRESENT = 0;
    private final int z;
    private final int x;
    private static final byte CHUNK_PRESENT = 1;
    private final baritone.cache.CachedChunk[][] chunks;

    // ========== МЕТОДЫ ==========

    public final synchronized baritone.cache.CachedChunk mostRecentlyModified() {
        // Байткод инструкций: 53
        // Доступ к полям: baritone.cache.CachedRegion.chunks, baritone.cache.CachedChunk.cacheTimestamp
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final synchronized void removeExpired() {
        // Байткод инструкций: 91
        // Числовые константы: 1000, 1000
        // Вызовы методов: baritone.Baritone.settings, java.lang.Long.longValue, java.lang.System.currentTimeMillis, java.io.PrintStream.println и другие...
        // Доступ к полям: baritone.api.Settings.cachedChunksExpirySeconds, baritone.api.Settings$Setting.value, baritone.cache.CachedRegion.chunks, baritone.cache.CachedChunk.cacheTimestamp, java.lang.System.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final switch.sP getBlock(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 28
        // Вызовы методов: baritone.cache.CachedChunk.getBlock
        // Доступ к полям: baritone.cache.CachedRegion.chunks, baritone.cache.CachedRegion.dimension
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.nio.file.Path getRegionFile(java.nio.file.Path arg0, int arg1, int arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: java.nio.file.Path.toString, java.nio.file.Paths.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final boolean isCached(int arg0, int arg1) {
        // Байткод инструкций: 17
        // Доступ к полям: baritone.cache.CachedRegion.chunks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final int getZ() {
        // Байткод инструкций: 3
        // Доступ к полям: baritone.cache.CachedRegion.z
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    CachedRegion(int arg0, int arg1, switch.FU arg2) {
        // Байткод инструкций: 20
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: baritone.cache.CachedRegion.chunks, baritone.cache.CachedRegion.x, baritone.cache.CachedRegion.z, baritone.cache.CachedRegion.hasUnsavedChanges, baritone.cache.CachedRegion.dimension
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final synchronized void save(java.lang.String arg0) {
        // Байткод инструкций: 368
        // Строковые константы: "Saved region successfully"
        // Числовые константы: 456022910
        // Вызовы методов: baritone.cache.CachedRegion.removeExpired, java.nio.file.Paths.get, java.nio.file.Files.exists, java.nio.file.Files.createDirectories, java.io.PrintStream.println и другие...
        // Доступ к полям: baritone.cache.CachedRegion.hasUnsavedChanges, java.lang.System.out, baritone.cache.CachedRegion.x, baritone.cache.CachedRegion.z, baritone.cache.CachedRegion.chunks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final synchronized void updateCachedChunk(int arg0, int arg1, baritone.cache.CachedChunk arg2) {
        // Байткод инструкций: 11
        // Доступ к полям: baritone.cache.CachedRegion.chunks, baritone.cache.CachedRegion.hasUnsavedChanges
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final int getX() {
        // Байткод инструкций: 3
        // Доступ к полям: baritone.cache.CachedRegion.x
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public synchronized void load(java.lang.String arg0) {
        // Байткод инструкций: 498
        // Строковые константы: "Malformed stream"
        // Числовые константы: 1000000, 32768, 456022910, 65535, 65535 и еще 2
        // Вызовы методов: java.nio.file.Paths.get, java.nio.file.Files.exists, java.nio.file.Files.createDirectories, baritone.cache.CachedRegion.getRegionFile, java.io.PrintStream.println и другие...
        // Доступ к полям: baritone.cache.CachedRegion.x, baritone.cache.CachedRegion.z, java.lang.System.out, baritone.cache.CachedRegion.chunks, baritone.cache.CachedRegion.hasUnsavedChanges
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final java.util.ArrayList getLocationsOf(java.lang.String arg0) {
        // Байткод инструкций: 49
        // Вызовы методов: java.util.ArrayList.<init>, baritone.cache.CachedChunk.getAbsoluteBlocks, java.util.ArrayList.addAll
        // Доступ к полям: baritone.cache.CachedRegion.chunks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
