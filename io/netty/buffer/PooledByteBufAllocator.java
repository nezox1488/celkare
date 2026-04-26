package io.netty.buffer;

// Декомпилировано с демаппингом из: io/netty/buffer/PooledByteBufAllocator.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class PooledByteBufAllocator extends io.netty.buffer.AbstractByteBufAllocator implements io.netty.buffer.ByteBufAllocatorMetricProvider {

    // ========== ПОЛЯ ==========
    private static final io.netty.util.internal.logging.InternalLogger logger;
    private static final int DEFAULT_NUM_HEAP_ARENA;
    private static final int DEFAULT_NUM_DIRECT_ARENA;
    private static final int DEFAULT_PAGE_SIZE;
    private static final int DEFAULT_MAX_ORDER;
    private static final int DEFAULT_TINY_CACHE_SIZE;
    private static final int DEFAULT_SMALL_CACHE_SIZE;
    private static final int DEFAULT_NORMAL_CACHE_SIZE;
    private static final int DEFAULT_MAX_CACHED_BUFFER_CAPACITY;
    private static final int DEFAULT_CACHE_TRIM_INTERVAL;
    private static final boolean DEFAULT_USE_CACHE_FOR_ALL_THREADS;
    private static final int DEFAULT_DIRECT_MEMORY_CACHE_ALIGNMENT;
    private static final int MIN_PAGE_SIZE = 4096;
    private static final int MAX_CHUNK_SIZE = 1073741824;
    public static final io.netty.buffer.PooledByteBufAllocator DEFAULT;
    private final io.netty.buffer.PoolArena[] heapArenas;
    private final io.netty.buffer.PoolArena[] directArenas;
    private final int tinyCacheSize;
    private final int smallCacheSize;
    private final int normalCacheSize;
    private final java.util.List heapArenaMetrics;
    private final java.util.List directArenaMetrics;
    private final io.netty.buffer.PooledByteBufAllocator$PoolThreadLocalCache threadCache;
    private final int chunkSize;
    private final io.netty.buffer.PooledByteBufAllocatorMetric metric;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public PooledByteBufAllocator() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.PooledByteBufAllocator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public PooledByteBufAllocator(boolean arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.buffer.PooledByteBufAllocator.<init>
        // Доступ к полям: io.netty.buffer.PooledByteBufAllocator.DEFAULT_NUM_HEAP_ARENA, io.netty.buffer.PooledByteBufAllocator.DEFAULT_NUM_DIRECT_ARENA, io.netty.buffer.PooledByteBufAllocator.DEFAULT_PAGE_SIZE, io.netty.buffer.PooledByteBufAllocator.DEFAULT_MAX_ORDER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public PooledByteBufAllocator(int arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.buffer.PooledByteBufAllocator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public PooledByteBufAllocator(boolean arg0, int arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.buffer.PooledByteBufAllocator.<init>
        // Доступ к полям: io.netty.buffer.PooledByteBufAllocator.DEFAULT_TINY_CACHE_SIZE, io.netty.buffer.PooledByteBufAllocator.DEFAULT_SMALL_CACHE_SIZE, io.netty.buffer.PooledByteBufAllocator.DEFAULT_NORMAL_CACHE_SIZE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public PooledByteBufAllocator(boolean arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7) {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.buffer.PooledByteBufAllocator.<init>
        // Доступ к полям: io.netty.buffer.PooledByteBufAllocator.DEFAULT_USE_CACHE_FOR_ALL_THREADS, io.netty.buffer.PooledByteBufAllocator.DEFAULT_DIRECT_MEMORY_CACHE_ALIGNMENT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public PooledByteBufAllocator(boolean arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, boolean arg8) {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.buffer.PooledByteBufAllocator.<init>
        // Доступ к полям: io.netty.buffer.PooledByteBufAllocator.DEFAULT_DIRECT_MEMORY_CACHE_ALIGNMENT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public PooledByteBufAllocator(boolean arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, boolean arg8, int arg9) {
        // Байткод инструкций: 230
        // Строковые константы: "nHeapArena: ", " (expected: >= 0)", "nDirectArea: " и еще 6
        // Вызовы методов: io.netty.buffer.AbstractByteBufAllocator.<init>, io.netty.buffer.PooledByteBufAllocator$PoolThreadLocalCache.<init>, io.netty.buffer.PooledByteBufAllocator.validateAndCalculateChunkSize, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // Доступ к полям: io.netty.buffer.PooledByteBufAllocator.threadCache, io.netty.buffer.PooledByteBufAllocator.tinyCacheSize, io.netty.buffer.PooledByteBufAllocator.smallCacheSize, io.netty.buffer.PooledByteBufAllocator.normalCacheSize, io.netty.buffer.PooledByteBufAllocator.chunkSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static io.netty.buffer.PoolArena[] newArenaArray(int arg0) {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static int validateAndCalculatePageShifts(int arg0) {
        // Байткод инструкций: 48
        // Строковые константы: "pageSize: ", " (expected: ", ")" и еще 2
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>, java.lang.Integer.numberOfLeadingZeros
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int validateAndCalculateChunkSize(int arg0, int arg1) {
        // Байткод инструкций: 61
        // Строковые константы: "maxOrder: ", " (expected: 0-14)", "pageSize (%d) << maxOrder (%d)..."
        // Числовые константы: 536870912, 1073741824
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>, java.lang.Integer.valueOf и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected io.netty.buffer.ByteBuf newHeapBuffer(int arg0, int arg1) {
        // Байткод инструкций: 40
        // Вызовы методов: io.netty.buffer.PooledByteBufAllocator$PoolThreadLocalCache.get, io.netty.buffer.PoolArena.allocate, io.netty.util.internal.PlatformDependent.hasUnsafe, io.netty.buffer.UnpooledUnsafeHeapByteBuf.<init>, io.netty.buffer.UnpooledHeapByteBuf.<init>
        // Доступ к полям: io.netty.buffer.PooledByteBufAllocator.threadCache, io.netty.buffer.PoolThreadCache.heapArena
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected io.netty.buffer.ByteBuf newDirectBuffer(int arg0, int arg1) {
        // Байткод инструкций: 38
        // Вызовы методов: io.netty.buffer.PooledByteBufAllocator$PoolThreadLocalCache.get, io.netty.buffer.PoolArena.allocate, io.netty.util.internal.PlatformDependent.hasUnsafe, io.netty.buffer.UnsafeByteBufUtil.newUnsafeDirectByteBuf, io.netty.buffer.UnpooledDirectByteBuf.<init>
        // Доступ к полям: io.netty.buffer.PooledByteBufAllocator.threadCache, io.netty.buffer.PoolThreadCache.directArena
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int defaultNumHeapArena() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.buffer.PooledByteBufAllocator.DEFAULT_NUM_HEAP_ARENA
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int defaultNumDirectArena() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.buffer.PooledByteBufAllocator.DEFAULT_NUM_DIRECT_ARENA
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int defaultPageSize() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.buffer.PooledByteBufAllocator.DEFAULT_PAGE_SIZE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int defaultMaxOrder() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.buffer.PooledByteBufAllocator.DEFAULT_MAX_ORDER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static boolean defaultUseCacheForAllThreads() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.buffer.PooledByteBufAllocator.DEFAULT_USE_CACHE_FOR_ALL_THREADS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean defaultPreferDirect() {
        // Байткод инструкций: 2
        // Вызовы методов: io.netty.util.internal.PlatformDependent.directBufferPreferred
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static int defaultTinyCacheSize() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.buffer.PooledByteBufAllocator.DEFAULT_TINY_CACHE_SIZE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int defaultSmallCacheSize() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.buffer.PooledByteBufAllocator.DEFAULT_SMALL_CACHE_SIZE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int defaultNormalCacheSize() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.buffer.PooledByteBufAllocator.DEFAULT_NORMAL_CACHE_SIZE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static boolean isDirectMemoryCacheAlignmentSupported() {
        // Байткод инструкций: 2
        // Вызовы методов: io.netty.util.internal.PlatformDependent.hasUnsafe
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isDirectBufferPooled() {
        // Байткод инструкций: 9
        // Доступ к полям: io.netty.buffer.PooledByteBufAllocator.directArenas
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean hasThreadLocalCache() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.PooledByteBufAllocator$PoolThreadLocalCache.isSet
        // Доступ к полям: io.netty.buffer.PooledByteBufAllocator.threadCache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void freeThreadLocalCache() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.PooledByteBufAllocator$PoolThreadLocalCache.remove
        // Доступ к полям: io.netty.buffer.PooledByteBufAllocator.threadCache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.buffer.PooledByteBufAllocatorMetric metric() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.buffer.PooledByteBufAllocator.metric
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int numHeapArenas() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.List.size
        // Доступ к полям: io.netty.buffer.PooledByteBufAllocator.heapArenaMetrics
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int numDirectArenas() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.List.size
        // Доступ к полям: io.netty.buffer.PooledByteBufAllocator.directArenaMetrics
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.util.List heapArenas() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.buffer.PooledByteBufAllocator.heapArenaMetrics
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List directArenas() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.buffer.PooledByteBufAllocator.directArenaMetrics
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int numThreadLocalCaches() {
        // Байткод инструкций: 44
        // Вызовы методов: java.util.concurrent.atomic.AtomicInteger.get
        // Доступ к полям: io.netty.buffer.PooledByteBufAllocator.heapArenas, io.netty.buffer.PooledByteBufAllocator.directArenas, io.netty.buffer.PoolArena.numThreadCaches
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int tinyCacheSize() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.buffer.PooledByteBufAllocator.tinyCacheSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int smallCacheSize() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.buffer.PooledByteBufAllocator.smallCacheSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int normalCacheSize() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.buffer.PooledByteBufAllocator.normalCacheSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final int chunkSize() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.buffer.PooledByteBufAllocator.chunkSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    final long usedHeapMemory() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.PooledByteBufAllocator.usedMemory
        // Доступ к полям: io.netty.buffer.PooledByteBufAllocator.heapArenas
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    final long usedDirectMemory() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.PooledByteBufAllocator.usedMemory
        // Доступ к полям: io.netty.buffer.PooledByteBufAllocator.directArenas
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private static long usedMemory(io.netty.buffer.PoolArena[] arg0) {
        // Байткод инструкций: 39
        // Числовые константы: -1, 9223372036854775807
        // Вызовы методов: io.netty.buffer.PoolArena.numActiveBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    final io.netty.buffer.PoolThreadCache threadCache() {
        // Байткод инструкций: 16
        // Вызовы методов: io.netty.buffer.PooledByteBufAllocator$PoolThreadLocalCache.get, java.lang.AssertionError.<init>
        // Доступ к полям: io.netty.buffer.PooledByteBufAllocator.threadCache, io.netty.buffer.PooledByteBufAllocator.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String dumpStats() {
        // Байткод инструкций: 94
        // Строковые константы: " heap arena(s):", " direct arena(s):"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: io.netty.buffer.PooledByteBufAllocator.heapArenas, io.netty.util.internal.StringUtil.NEWLINE, io.netty.buffer.PooledByteBufAllocator.directArenas
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBufAllocatorMetric metric() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.buffer.PooledByteBufAllocator.metric
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static io.netty.buffer.PoolArena[] access$000(io.netty.buffer.PooledByteBufAllocator arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.buffer.PooledByteBufAllocator.heapArenas
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static io.netty.buffer.PoolArena[] access$100(io.netty.buffer.PooledByteBufAllocator arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.buffer.PooledByteBufAllocator.directArenas
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int access$200(io.netty.buffer.PooledByteBufAllocator arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.buffer.PooledByteBufAllocator.tinyCacheSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int access$300(io.netty.buffer.PooledByteBufAllocator arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.buffer.PooledByteBufAllocator.smallCacheSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int access$400(io.netty.buffer.PooledByteBufAllocator arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.buffer.PooledByteBufAllocator.normalCacheSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int access$500() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.buffer.PooledByteBufAllocator.DEFAULT_MAX_CACHED_BUFFER_CAPACITY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int access$600() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.buffer.PooledByteBufAllocator.DEFAULT_CACHE_TRIM_INTERVAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
