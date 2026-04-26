package io.netty.buffer;

// Декомпилировано с демаппингом из: io/netty/buffer/PoolThreadCache.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class PoolThreadCache {

    // ========== ПОЛЯ ==========
    private static final io.netty.util.internal.logging.InternalLogger logger;
    final io.netty.buffer.PoolArena heapArena;
    final io.netty.buffer.PoolArena directArena;
    private final io.netty.buffer.PoolThreadCache$MemoryRegionCache[] tinySubPageHeapCaches;
    private final io.netty.buffer.PoolThreadCache$MemoryRegionCache[] smallSubPageHeapCaches;
    private final io.netty.buffer.PoolThreadCache$MemoryRegionCache[] tinySubPageDirectCaches;
    private final io.netty.buffer.PoolThreadCache$MemoryRegionCache[] smallSubPageDirectCaches;
    private final io.netty.buffer.PoolThreadCache$MemoryRegionCache[] normalHeapCaches;
    private final io.netty.buffer.PoolThreadCache$MemoryRegionCache[] normalDirectCaches;
    private final int numShiftsNormalDirect;
    private final int numShiftsNormalHeap;
    private final int freeSweepAllocationThreshold;
    private int allocations;

    // ========== МЕТОДЫ ==========

    PoolThreadCache(io.netty.buffer.PoolArena arg0, io.netty.buffer.PoolArena arg1, int arg2, int arg3, int arg4, int arg5, int arg6) {
        // Байткод инструкций: 156
        // Строковые константы: "maxCachedBufferCapacity: ", " (expected: >= 0)", "freeSweepAllocationThreshold: " и еще 1
        // Вызовы методов: java.lang.Object.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init> и другие...
        // Доступ к полям: io.netty.buffer.PoolThreadCache.freeSweepAllocationThreshold, io.netty.buffer.PoolThreadCache.heapArena, io.netty.buffer.PoolThreadCache.directArena, io.netty.buffer.PoolArena$SizeClass.Tiny, io.netty.buffer.PoolThreadCache.tinySubPageDirectCaches
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static io.netty.buffer.PoolThreadCache$MemoryRegionCache[] createSubPageCaches(int arg0, int arg1, io.netty.buffer.PoolArena$SizeClass arg2) {
        // Байткод инструкций: 30
        // Вызовы методов: io.netty.buffer.PoolThreadCache$SubPageMemoryRegionCache.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static io.netty.buffer.PoolThreadCache$MemoryRegionCache[] createNormalCaches(int arg0, int arg1, io.netty.buffer.PoolArena arg2) {
        // Байткод инструкций: 44
        // Вызовы методов: java.lang.Math.min, io.netty.buffer.PoolThreadCache.log2, java.lang.Math.max, io.netty.buffer.PoolThreadCache$NormalMemoryRegionCache.<init>
        // Доступ к полям: io.netty.buffer.PoolArena.chunkSize, io.netty.buffer.PoolArena.pageSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static int log2(int arg0) {
        // Байткод инструкций: 15
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    boolean allocateTiny(io.netty.buffer.PoolArena arg0, io.netty.buffer.PooledByteBuf arg1, int arg2, int arg3) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.buffer.PoolThreadCache.cacheForTiny, io.netty.buffer.PoolThreadCache.allocate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    boolean allocateSmall(io.netty.buffer.PoolArena arg0, io.netty.buffer.PooledByteBuf arg1, int arg2, int arg3) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.buffer.PoolThreadCache.cacheForSmall, io.netty.buffer.PoolThreadCache.allocate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    boolean allocateNormal(io.netty.buffer.PoolArena arg0, io.netty.buffer.PooledByteBuf arg1, int arg2, int arg3) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.buffer.PoolThreadCache.cacheForNormal, io.netty.buffer.PoolThreadCache.allocate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean allocate(io.netty.buffer.PoolThreadCache$MemoryRegionCache arg0, io.netty.buffer.PooledByteBuf arg1, int arg2) {
        // Байткод инструкций: 28
        // Вызовы методов: io.netty.buffer.PoolThreadCache$MemoryRegionCache.allocate, io.netty.buffer.PoolThreadCache.trim
        // Доступ к полям: io.netty.buffer.PoolThreadCache.allocations, io.netty.buffer.PoolThreadCache.freeSweepAllocationThreshold
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    boolean add(io.netty.buffer.PoolArena arg0, io.netty.buffer.PoolChunk arg1, long arg2, int arg3, io.netty.buffer.PoolArena$SizeClass arg4) {
        // Байткод инструкций: 16
        // Вызовы методов: io.netty.buffer.PoolThreadCache.cache, io.netty.buffer.PoolThreadCache$MemoryRegionCache.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private io.netty.buffer.PoolThreadCache$MemoryRegionCache cache(io.netty.buffer.PoolArena arg0, int arg1, io.netty.buffer.PoolArena$SizeClass arg2) {
        // Байткод инструкций: 28
        // Вызовы методов: io.netty.buffer.PoolArena$SizeClass.ordinal, io.netty.buffer.PoolThreadCache.cacheForNormal, io.netty.buffer.PoolThreadCache.cacheForSmall, io.netty.buffer.PoolThreadCache.cacheForTiny, java.lang.Error.<init>
        // Доступ к полям: io.netty.buffer.PoolThreadCache$1.$SwitchMap$io$netty$buffer$PoolArena$SizeClass
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void free() {
        // Байткод инструкций: 56
        // Строковые константы: "Freed {} thread-local buffer(s..."
        // Вызовы методов: io.netty.buffer.PoolThreadCache.free, io.netty.util.internal.logging.InternalLogger.isDebugEnabled, java.lang.Integer.valueOf, java.lang.Thread.currentThread, java.lang.Thread.getName и другие...
        // Доступ к полям: io.netty.buffer.PoolThreadCache.tinySubPageDirectCaches, io.netty.buffer.PoolThreadCache.smallSubPageDirectCaches, io.netty.buffer.PoolThreadCache.normalDirectCaches, io.netty.buffer.PoolThreadCache.tinySubPageHeapCaches, io.netty.buffer.PoolThreadCache.smallSubPageHeapCaches
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static int free(io.netty.buffer.PoolThreadCache$MemoryRegionCache[] arg0) {
        // Байткод инструкций: 32
        // Вызовы методов: io.netty.buffer.PoolThreadCache.free
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int free(io.netty.buffer.PoolThreadCache$MemoryRegionCache arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.buffer.PoolThreadCache$MemoryRegionCache.free
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    void trim() {
        // Байткод инструкций: 19
        // Вызовы методов: io.netty.buffer.PoolThreadCache.trim
        // Доступ к полям: io.netty.buffer.PoolThreadCache.tinySubPageDirectCaches, io.netty.buffer.PoolThreadCache.smallSubPageDirectCaches, io.netty.buffer.PoolThreadCache.normalDirectCaches, io.netty.buffer.PoolThreadCache.tinySubPageHeapCaches, io.netty.buffer.PoolThreadCache.smallSubPageHeapCaches
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void trim(io.netty.buffer.PoolThreadCache$MemoryRegionCache[] arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: io.netty.buffer.PoolThreadCache.trim
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void trim(io.netty.buffer.PoolThreadCache$MemoryRegionCache arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.PoolThreadCache$MemoryRegionCache.trim
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private io.netty.buffer.PoolThreadCache$MemoryRegionCache cacheForTiny(io.netty.buffer.PoolArena arg0, int arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: io.netty.buffer.PoolArena.tinyIdx, io.netty.buffer.PoolArena.isDirect, io.netty.buffer.PoolThreadCache.cache
        // Доступ к полям: io.netty.buffer.PoolThreadCache.tinySubPageDirectCaches, io.netty.buffer.PoolThreadCache.tinySubPageHeapCaches
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private io.netty.buffer.PoolThreadCache$MemoryRegionCache cacheForSmall(io.netty.buffer.PoolArena arg0, int arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: io.netty.buffer.PoolArena.smallIdx, io.netty.buffer.PoolArena.isDirect, io.netty.buffer.PoolThreadCache.cache
        // Доступ к полям: io.netty.buffer.PoolThreadCache.smallSubPageDirectCaches, io.netty.buffer.PoolThreadCache.smallSubPageHeapCaches
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private io.netty.buffer.PoolThreadCache$MemoryRegionCache cacheForNormal(io.netty.buffer.PoolArena arg0, int arg1) {
        // Байткод инструкций: 26
        // Вызовы методов: io.netty.buffer.PoolArena.isDirect, io.netty.buffer.PoolThreadCache.log2, io.netty.buffer.PoolThreadCache.cache
        // Доступ к полям: io.netty.buffer.PoolThreadCache.numShiftsNormalDirect, io.netty.buffer.PoolThreadCache.normalDirectCaches, io.netty.buffer.PoolThreadCache.numShiftsNormalHeap, io.netty.buffer.PoolThreadCache.normalHeapCaches
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static io.netty.buffer.PoolThreadCache$MemoryRegionCache cache(io.netty.buffer.PoolThreadCache$MemoryRegionCache[] arg0, int arg1) {
        // Байткод инструкций: 16
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
