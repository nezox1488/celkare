package baritone.cache;

// Декомпилировано с демаппингом из: baritone/cache/CachedWorld.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public final class CachedWorld implements baritone.api.cache.ICachedWorld, baritone.api.utils.Helper {

    // ========== ПОЛЯ ==========
    final java.util.Map toPackMap;
    private static final int REGION_MAX = 58594;
    private final switch.FU dimension;
    private final java.lang.String directory;
    final java.util.concurrent.LinkedBlockingQueue toPackQueue;
    private it.unimi.dsi.fastutil.longs.Long2ObjectMap cachedRegions;

    // ========== МЕТОДЫ ==========

    public final void reloadAllFromDisk() {
        // Байткод инструкций: 20
        // Числовые константы: 1000000, 1000000
        // Вызовы методов: java.lang.System.nanoTime, baritone.cache.CachedWorld.allRegions, java.util.List.forEach, java.io.PrintStream.println
        // Доступ к полям: java.lang.System.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void updateCachedChunk(baritone.cache.CachedChunk arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: baritone.cache.CachedWorld.getOrCreateRegion, baritone.cache.CachedRegion.updateCachedChunk
        // Доступ к полям: baritone.cache.CachedChunk.x, baritone.cache.CachedChunk.z
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final java.util.ArrayList getLocationsOf(java.lang.String arg0, int arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 85
        // Вызовы методов: java.util.ArrayList.<init>, baritone.cache.CachedWorld.getOrCreateRegion, baritone.cache.CachedRegion.getLocationsOf, java.util.ArrayList.addAll, java.util.ArrayList.size и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void queueForPacking(switch.afX arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: switch.afX.super, java.util.Map.put, java.util.concurrent.LinkedBlockingQueue.add
        // Доступ к полям: baritone.cache.CachedWorld.toPackMap, baritone.cache.CachedWorld.toPackQueue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private synchronized baritone.cache.CachedRegion getOrCreateRegion(int arg0, int arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: baritone.cache.CachedWorld.getRegionID, it.unimi.dsi.fastutil.longs.Long2ObjectMap.computeIfAbsent
        // Доступ к полям: baritone.cache.CachedWorld.cachedRegions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void lambda$reloadAllFromDisk$3(baritone.cache.CachedRegion arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: baritone.cache.CachedRegion.load
        // Доступ к полям: baritone.cache.CachedWorld.directory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean isRegionInWorld(int arg0, int arg1) {
        // Байткод инструкций: 18
        // Числовые константы: 58594, -58594, 58594, -58594
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private synchronized void prune() {
        // Байткод инструкций: 89
        // Числовые константы: 1024.0
        // Вызовы методов: baritone.Baritone.settings, java.lang.Boolean.booleanValue, baritone.cache.CachedWorld.guessPosition, baritone.cache.CachedWorld.allRegions, java.util.List.iterator и другие...
        // Доступ к полям: baritone.api.Settings.pruneRegionsFromRAM, baritone.api.Settings$Setting.value, baritone.api.Settings.censorCoordinates, baritone.cache.CachedWorld.cachedRegions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private synchronized java.util.List allRegions() {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ObjectMap.values, java.util.ArrayList.<init>
        // Доступ к полям: baritone.cache.CachedWorld.cachedRegions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void tryLoadFromDisk(int arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: baritone.cache.CachedWorld.getOrCreateRegion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private switch.acA guessPosition() {
        // Байткод инструкций: 99
        // Вызовы методов: baritone.api.BaritoneAPI.getProvider, baritone.api.IBaritoneProvider.getAllBaritones, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next и другие...
        // Доступ к полям: baritone.cache.CachedChunk.cacheTimestamp, baritone.cache.CachedChunk.x, baritone.cache.CachedChunk.z
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void save() {
        // Байткод инструкций: 40
        // Строковые константы: "Not saving to disk; chunk cach..."
        // Числовые константы: 1000000, 1000000
        // Вызовы методов: baritone.Baritone.settings, java.lang.Boolean.booleanValue, java.io.PrintStream.println, baritone.cache.CachedWorld.allRegions, java.util.List.forEach
        // Доступ к полям: baritone.api.Settings.chunkCaching, baritone.api.Settings$Setting.value, java.lang.System.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$new$0() {
        // Байткод инструкций: 14
        // Числовые константы: 30000, 600000
        // Вызовы методов: java.lang.Thread.sleep, baritone.cache.CachedWorld.save, java.lang.InterruptedException.printStackTrace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final boolean regionLoaded(int arg0, int arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: baritone.cache.CachedWorld.getRegion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final boolean isCached(int arg0, int arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: baritone.cache.CachedWorld.getRegion, baritone.cache.CachedRegion.isCached
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public baritone.api.cache.ICachedRegion getRegion(int arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: baritone.cache.CachedWorld.getRegion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void lambda$save$1(baritone.cache.CachedRegion arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: baritone.cache.CachedRegion.removeExpired
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$save$2(baritone.cache.CachedRegion arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: baritone.cache.CachedRegion.save
        // Доступ к полям: baritone.cache.CachedWorld.directory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private baritone.cache.CachedRegion lambda$getOrCreateRegion$4(int arg0, int arg1, long arg2) {
        // Байткод инструкций: 14
        // Вызовы методов: baritone.cache.CachedRegion.<init>, baritone.cache.CachedRegion.load
        // Доступ к полям: baritone.cache.CachedWorld.dimension, baritone.cache.CachedWorld.directory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final synchronized baritone.cache.CachedRegion getRegion(int arg0, int arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: baritone.cache.CachedWorld.getRegionID, it.unimi.dsi.fastutil.longs.Long2ObjectMap.get
        // Доступ к полям: baritone.cache.CachedWorld.cachedRegions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private long getRegionID(int arg0, int arg1) {
        // Байткод инструкций: 20
        // Числовые константы: 4294967295, 4294967295
        // Вызовы методов: baritone.cache.CachedWorld.isRegionInWorld
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    CachedWorld(java.nio.file.Path arg0, switch.FU arg1) {
        // Байткод инструкций: 55
        // Вызовы методов: java.lang.Object.<init>, it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap.<init>, java.util.concurrent.LinkedBlockingQueue.<init>, java.util.concurrent.ConcurrentHashMap.<init>, java.nio.file.Files.exists и другие...
        // Доступ к полям: baritone.cache.CachedWorld.cachedRegions, baritone.cache.CachedWorld.toPackQueue, baritone.cache.CachedWorld.toPackMap, baritone.cache.CachedWorld.directory, baritone.cache.CachedWorld.dimension
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
